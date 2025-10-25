package src;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.LinkedHashMap;
import java.util.Map;

public class ZodiacDBFetcher {

    // --- Configuration: UPDATE THESE DETAILS ---
    private static final String DB_URL = "jdbc:mysql://localhost:3306/zcalc?serverTimezone=UTC";
    private static final String DB_USER = "root"; // e.g., "root"
    private static final String DB_PASS = "SiriusBlack@369"; 
    // ------------------------------------------

    private Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. Ensure the JAR is in the classpath.", e);
        }
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
    }
    
    // --- Public Fetcher Method ---

    public Map<String, String> getZodiacDetails(String type, int day, int month, int year) throws SQLException {
        String signName = "";
        String tableName = "";
        
        switch (type) {
            case "Western Zodiac":
                signName = getWesternSignName(day, month);
                tableName = "western_zodiac";
                break;
            case "Egyptian Zodiac":
                signName = getEgyptianSignName(day, month);
                tableName = "egyptian_zodiac";
                break;
            case "Celtic Zodiac":
                signName = getCelticSignName(day, month);
                tableName = "celtic_zodiac";
                break;
            case "Mayan Zodiac": // NEW
                signName = getMayanSignName(day, month);
                tableName = "mayan_tzolkin_zodiac";
                break;
            case "Chinese Zodiac":
                return getChineseZodiac(year);
            default:
                return new LinkedHashMap<>();
        }
        
        // Fetch all data for the determined sign from the corresponding table
        return fetchDetailsFromDB(tableName, signName);
    }
    
    // --- Chinese Zodiac (Year-based, direct index lookup) ---

    public Map<String, String> getChineseZodiac(int year) throws SQLException {
        if (year < 4) { // Earliest practical year for calculation
            Map<String, String> error = new LinkedHashMap<>();
            error.put("Error", "Year must be 4 AD or later for this calculation.");
            return error;
        }
        
        // The Chinese Zodiac cycle index: (Year - 4) % 12
        int yearIndex = (year - 4) % 12;

        String sql = "SELECT * FROM chinese_zodiac WHERE year_index = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, yearIndex);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToDetails(rs);
                }
            }
        }
        return new LinkedHashMap<>();
    }


    // --- Core Database Fetcher (Generic) ---

    private Map<String, String> fetchDetailsFromDB(String tableName, String signName) throws SQLException {
        Map<String, String> details = new LinkedHashMap<>();
        if (signName.isEmpty() || tableName.isEmpty()) return details;
        
        String sql = "SELECT * FROM " + tableName + " WHERE zodiac_name = ?";
        
        try (Connection conn = getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, signName);
            
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToDetails(rs);
                }
            }
        }
        return details;
    }
    
    // Helper method to map all columns from a ResultSet row into a Map
    private Map<String, String> mapResultSetToDetails(ResultSet rs) throws SQLException {
        Map<String, String> details = new LinkedHashMap<>();
        ResultSetMetaData rsmd = rs.getMetaData();
        int columnCount = rsmd.getColumnCount();
        
        for (int i = 1; i <= columnCount; i++) {
            String columnName = rsmd.getColumnLabel(i);
            String value = rs.getString(i);
            
            // Skip the internal date/index columns used only for the lookup
            if (columnName.contains("month") || columnName.contains("day") || columnName.equals("year_index")) {
                continue; 
            }
            
            // Use a readable key format
            String key = formatColumnName(columnName);
            details.put(key, value);
        }
        return details;
    }
    
    // Converts snake_case from DB to human-readable format
    private String formatColumnName(String dbName) {
        if (dbName.equals("zodiac_name") || dbName.equals("tzolkin_sign_name")) {
            return "Zodiac Sign";
        }
        String temp = dbName.replace('_', ' ');
        // Capitalize first letter and subsequent words
        StringBuilder sb = new StringBuilder();
        boolean capitalizeNext = true;
        for (char c : temp.toCharArray()) {
            if (Character.isWhitespace(c)) {
                sb.append(c);
                capitalizeNext = true;
            } else if (capitalizeNext) {
                sb.append(Character.toUpperCase(c));
                capitalizeNext = false;
            } else {
                sb.append(c);
            }
        }
        return sb.toString().trim();
    }

    // --- Date-to-Sign Logic (Kept in Java for complex boundary checks) ---

    private String getWesternSignName(int day, int month) {
        if ((month == 1 && day >= 20) || (month == 2 && day <= 18)) return "Aquarius ♒︎";
        if ((month == 2 && day >= 19) || (month == 3 && day <= 20)) return "Pisces ♓︎";
        if ((month == 3 && day >= 21) || (month == 4 && day <= 19)) return "Aries ♈︎";
        if ((month == 4 && day >= 20) || (month == 5 && day <= 20)) return "Taurus ♉︎";
        if ((month == 5 && day >= 21) || (month == 6 && day <= 20)) return "Gemini ♊︎";
        if ((month == 6 && day >= 21) || (month == 7 && day <= 22)) return "Cancer ♋︎";
        if ((month == 7 && day >= 23) || (month == 8 && day <= 22)) return "Leo ♌︎";
        if ((month == 8 && day >= 23) || (month == 9 && day <= 22)) return "Virgo ♍︎";
        if ((month == 9 && day >= 23) || (month == 10 && day <= 22)) return "Libra ♎︎";
        if ((month == 10 && day >= 23) || (month == 11 && day <= 21)) return "Scorpio ♏︎";
        if ((month == 11 && day >= 22) || (month == 12 && day <= 21)) return "Sagittarius ♐︎";
        return "Capricorn ♑︎";
    }
    
    private String getEgyptianSignName(int day, int month) {
        if ((month == 1 && day >= 1 && day <= 15) || (month == 12 && day >= 16 && day <= 31)) return "Amun 𓀃";
        if ((month == 1 && day >= 16) || (month == 2 && day <= 15)) return "Ra 𓀎";
        if ((month == 2 && day >= 16) || (month == 3 && day <= 15)) return "Osiris 𓀷";
        if ((month == 3 && day >= 16) || (month == 4 && day <= 15)) return "Isis 𓁖";
        if ((month == 4 && day >= 16) || (month == 5 && day <= 15)) return "Horus 𓁭";
        if ((month == 5 && day >= 16) || (month == 6 && day <= 15)) return "Seth 𓁯";
        if ((month == 6 && day >= 16) || (month == 7 && day <= 15)) return "Anubis 𓁢";
        if ((month == 7 && day >= 16) || (month == 8 && day <= 15)) return "Thoth 𓁟";
        if ((month == 8 && day >= 16) || (month == 9 && day <= 15)) return "Sekhmet 𓁈";
        if ((month == 9 && day >= 16) || (month == 10 && day <= 15)) return "Bastet 𓁛";
        if ((month == 10 && day >= 16) || (month == 11 && day <= 15)) return "Mut 𓁖";
        if ((month == 11 && day >= 16) || (month == 12 && day <= 15)) return "Geb 𓅋";
        return "";
    }
    
    private String getCelticSignName(int day, int month) {
        if ((month == 3 && day >= 1 && day <= 20) || (month == 2 && day >= 21)) return "Willow 🌿";
        if ((month == 3 && day >= 21) || (month == 4 && day <= 19)) return "Ash 🌳";
        if ((month == 4 && day >= 20) || (month == 5 && day <= 12)) return "Oak 🌳"; 
        if ((month == 5 && day >= 13) || (month == 6 && day <= 9)) return "Hawthorn 🌸";
        if ((month == 6 && day >= 10) || (month == 7 && day <= 7)) return "Oak 🌳";
        if ((month == 7 && day >= 8) || (month == 8 && day <= 4)) return "Vine 🍇";
        if ((month == 8 && day >= 5) || (month == 9 && day <= 1)) return "Reed 🌾";
        if ((month == 9 && day >= 2) || (month == 10 && day <= 28)) return "Elder 🌼";
        if ((month == 10 && day >= 29) || (month == 11 && day <= 24)) return "Rowan 🍒";
        if ((month == 11 && day >= 25) || (month == 12 && day <= 23)) return "Birch 🌳";
        if ((month == 12 && day >= 24) || (month == 1 && day <= 20)) return "Yew 🌲"; 
        if ((month == 1 && day >= 21) || (month == 2 && day <= 20)) return "Yew 🌲";
        return ""; 
    }
    
    private String getMayanSignName(int day, int month) {
        // Use MMDD format for simple integer range check
        int dateKey = month * 100 + day;

        if (dateKey >= 502 && dateKey <= 521) return "Imix (Dragon) 🐉";
        if (dateKey >= 522 && dateKey <= 610) return "Ik (Wind) 🌬️";
        if (dateKey >= 611 && dateKey <= 630) return "Akbal (Night) 🌙";
        if (dateKey >= 701 && dateKey <= 720) return "K'at (Net) 🕸️";
        if (dateKey >= 721 && dateKey <= 809) return "Kan (Serpent) 🐍";
        if (dateKey >= 810 && dateKey <= 829) return "Cimi (Death) 💀";
        if (dateKey >= 830 && dateKey <= 918) return "Manik (Deer) 🦌";
        if (dateKey >= 919 && dateKey <= 1008) return "Lamat (Star) ⭐";
        if (dateKey >= 1009 && dateKey <= 1028) return "Muluk (Water) 🌊";
        if (dateKey >= 1029 && dateKey <= 1117) return "Ok (Dog) 🐕";
        if (dateKey >= 1118 && dateKey <= 1207) return "Chuen (Monkey) 🐒";
        
        // Split across the year end (Dec 28 - Jan 1)
        if (dateKey >= 1228 || dateKey <= 116) return "Ben (Reed) 🌱"; 
        if (dateKey >= 1208 && dateKey <= 1227) return "Eb (Road) 🛣️"; 

        if (dateKey >= 117 && dateKey <= 205) return "Ix (Jaguar) 🐆";
        if (dateKey >= 206 && dateKey <= 225) return "Men (Eagle) 🦅";
        if (dateKey >= 226 && dateKey <= 317) return "Cib (Owl) 🦉";
        if (dateKey >= 318 && dateKey <= 406) return "Caban (Earth) 🌍";
        if (dateKey >= 407 && dateKey <= 426) return "Etznab (Flint) 🔪";
        if (dateKey >= 427 && dateKey <= 501) return "Cauac (Storm) ⛈️";
        if (dateKey >= 517 && dateKey <= 521) return "Ahau (Sun) ☀️"; 

        return "";
    }
}