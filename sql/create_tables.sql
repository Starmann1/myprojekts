-- create_tables.sql
-- Run this script on your MySQL database named 'zcalc'

DROP TABLE IF EXISTS western_zodiac;
DROP TABLE IF EXISTS egyptian_zodiac;
DROP TABLE IF EXISTS celtic_zodiac;
DROP TABLE IF EXISTS chinese_zodiac;
DROP TABLE IF EXISTS mayan_tzolkin_zodiac;


-- --------------------------------------------------------------------
-- 1. Western Zodiac Table
-- --------------------------------------------------------------------
CREATE TABLE western_zodiac (
    zodiac_name VARCHAR(50) NOT NULL PRIMARY KEY,
    month_start INT NOT NULL,
    day_start INT NOT NULL,
    
    personality_traits TEXT,
    polarity VARCHAR(15), 
    ruling_planet VARCHAR(20),
    ruling_house VARCHAR(20),
    spirit_color VARCHAR(20),
    lucky_gem VARCHAR(50),
    flower VARCHAR(50),
    top_love_match VARCHAR(50)
);

INSERT INTO western_zodiac (zodiac_name, month_start, day_start, personality_traits, polarity, ruling_planet, ruling_house, spirit_color, lucky_gem, flower, top_love_match) VALUES
('Capricorn ♑︎', 12, 22, 'Responsible, disciplined, self-control, good managers. 💼', 'Negative (-)', 'Saturn ♄', '10th House', 'Dark Blue 💙', 'Lapis Lazuli 💎', 'Pansy 🌸', 'Virgo ♍︎'),
('Aquarius ♒︎', 1, 20, 'Progressive, original, independent, humanitarian. 🌍', 'Positive (+)', 'Uranus ♅', '11th House', 'Sky Blue 💙', 'Amethyst 💜', 'Orchid 🌺', 'Sagittarius ♐︎'),
('Pisces ♓︎', 2, 19, 'Compassionate, artistic, intuitive, gentle, wise, musical. 🎨', 'Negative (-)', 'Neptune ♆', '12th House', 'Sea Green 💚', 'Moonstone 🌙', 'Water Lily 🌼', 'Virgo ♍︎'),
('Aries ♈︎', 3, 21, 'Courageous, determined, confident, enthusiastic, optimistic, honest, passionate. 🔥', 'Positive (+)', 'Mars ♂', '1st House', 'Red ❤️', 'Diamond 💎', 'Thistle & Honeysuckle 🌿', 'Sagittarius ♐︎'),
('Taurus ♉︎', 4, 20, 'Reliable, patient, practical, devoted, responsible, stable. 🌱', 'Negative (-)', 'Venus ♀', '2nd House', 'Pink 🩷', 'Emerald 💚', 'Rose 🌹, Poppy & Foxglove 🌸', 'Cancer ♋︎ & Virgo ♍︎'),
('Gemini ♊︎', 5, 21, 'Gentle, affectionate, curious, adaptable, ability to learn quickly and exchange ideas. 💬', 'Positive (+)', 'Mercury ☿', '3rd House', 'Yellow 💛', 'Tiger''s Eye 🐅, Emerald 💚', 'Lavender & Lily of the Valley 🌸', 'Aries ♈︎ & Leo'),
('Cancer ♋︎', 6, 21, 'Tenacious, highly imaginative, loyal, emotional, sympathetic, persuasive. 💖', 'Negative (-)', 'Moon ☾', '4th House', 'Violet 💜', 'Ruby ❤️, Pearl 🦪', 'Orchid & White Rose 🌼', 'Taurus ♉︎ & Pisces ♓︎'),
('Leo ♌︎', 7, 23, 'Creative, passionate, generous, warm-hearted, cheerful, humorous. 🌞', 'Positive (+)', 'Sun ☉', '5th House', 'Gold ⭐', 'Carnelian 🔴', 'Sunflower 🌻 & Marigold 🌼', 'Libra'),
('Virgo ♍︎', 8, 23, 'Loyal, analytical, kind, hardworking, practical. 📊', 'Negative (-)', 'Mercury ☿', '6th House', 'Silver 🩶', 'Peridot 💚', 'Sunflower 🌻 & Marigold 🌼', 'Cancer ♋︎'),
('Libra ♎︎', 9, 23, 'Cooperative, diplomatic, gracious, fair-minded, social. 🤝', 'Positive (+)', 'Venus', '7th House', 'Blue 💙', 'Sapphire 💙', 'Rose 🌹', 'Gemini ♊︎'),
('Scorpio ♏︎', 10, 23, 'Resourceful, brave, passionate, stubborn, a true friend. 🦂', 'Negative (-)', 'Pluto ♇', '8th House', 'Black 🖤', 'Topaz 💛, Opal 🌈', 'Hibiscus & Geraniums 🌺', 'Cancer ♋︎'),
('Sagittarius ♐︎', 11, 22, 'Generous, idealistic, great sense of humor. 🎉', 'Positive (+)', 'Jupiter ♃', '9th House', 'Light Blue 💙', 'Topaz 💛', 'Carnations & Crocuses 🌷', 'Aries ♈︎');


-- --------------------------------------------------------------------
-- 2. Egyptian Zodiac Table
-- --------------------------------------------------------------------
CREATE TABLE egyptian_zodiac (
    zodiac_name VARCHAR(50) NOT NULL PRIMARY KEY,
    month_id_main INT NOT NULL, 
    day_start_main INT NOT NULL, 
    day_end_main INT NOT NULL,
    
    personality_traits TEXT,
    element VARCHAR(10),
    quality VARCHAR(20),
    polarity VARCHAR(15), 
    ruling_planet VARCHAR(20),
    spirit_color VARCHAR(20),
    lucky_gem VARCHAR(50),
    flower VARCHAR(50)
);

INSERT INTO egyptian_zodiac (zodiac_name, month_id_main, day_start_main, day_end_main, personality_traits, element, quality, polarity, ruling_planet, spirit_color, lucky_gem, flower) VALUES
('Amun 𓀃', 1, 1, 15, 'Mysterious, powerful, and protective. 🛡️', 'Fire 🜂', 'Leader 👑', 'Positive (+)', 'Sun ☉', 'Gold ⭐', 'Sunstone ☀️', 'Sunflower 🌻'),
('Ra 𓀎', 1, 16, 15, 'Energetic, creative, and optimistic. ☀️', 'Fire 🜂', 'Creator 🎨', 'Positive (+)', 'Sun ☉', 'Yellow 💛', 'Amber 🍂', 'Marigold 🌼'),
('Osiris 𓀷', 2, 16, 15, 'Wise, nurturing, and protective. 🌱', 'Earth 🜃', 'Rebirth ♻️', 'Positive (+)', 'Saturn ♄', 'Green 💚', 'Onyx ⚫', 'Lily 🌸'),
('Isis 𓁖', 3, 16, 15, 'Compassionate, loving, and intuitive. ❤️', 'Water 🜄', 'Healer 🩺', 'Negative (-)', 'Moon ☾', 'White 🤍', 'Moonstone 🌙', 'Jasmine 🌼'),
('Horus 𓁭', 4, 16, 15, 'Visionary, ambitious, and strong-willed. 💪', 'Air 🜁', 'Courageous 🦸', 'Positive', 'Sun ☉', 'Blue 💙', 'Sapphire 💎', 'Rose 🌹'),
('Seth 𓁯', 5, 16, 15, 'Independent, assertive, and dynamic. ⚡', 'Fire 🜂', 'Warrior ⚔️', 'Negative (-)', 'Mars ♂', 'Black 🖤', 'Garnet ❤️', 'Cactus Flower 🌵'),
('Anubis 𓁢', 6, 16, 15, 'Mysterious, protective, and loyal. 🐾', 'Earth 🜃', 'Transformative 🔄', 'Negative (-)', 'Pluto ♇', 'Black 🖤', 'Obsidian ⚫', 'Gladiolus 🌼'),
('Thoth 𓁟', 7, 16, 15, 'Intelligent, wise, and communicative. 🧠', 'Air 🜁', 'Knowledgeable 📚', 'Positive (+)', 'Mercury ☿', 'Yellow 💛', 'Emerald 💚', 'Daffodil 🌼'),
('Sekhmet 𓁈', 8, 16, 15, 'Strong, fierce, and protective. 🦁', 'Fire 🜂', 'Fierce 🐅', 'Positive (+)', 'Mars ♂', 'Red ❤️', 'Carnelian 🔴', 'Hibiscus 🌺'),
('Bastet 𓁛', 9, 16, 15, 'Nurturing, playful, and loving. 🌼', 'Fire 🜂', 'Protector 🛡️', 'Positive (+)', 'Venus ♀', 'Red ❤️', 'Ruby ❤️', 'Carnation 🌸'),
('Mut 𓁖', 10, 16, 15, 'Mysterious, intuitive, and spiritual. 🌌', 'Water 🜄', 'Nurturer 🤱', 'Negative (-)', 'Moon ☾', 'Silver 🩶', 'Pearl 🦪', 'Lotus 🌸'),
('Geb 𓅋', 11, 16, 15, 'Grounded, nurturing, and stable. 🌍', 'Earth 🜃', 'Grounded 🌍', 'Negative (-)', 'Venus ♀', 'Brown 🤎', 'Turquoise 💙', 'Dandelion 🌼');


-- --------------------------------------------------------------------
-- 3. Celtic Zodiac Table
-- --------------------------------------------------------------------
CREATE TABLE celtic_zodiac (
    zodiac_name VARCHAR(50) NOT NULL PRIMARY KEY,
    month_start INT NOT NULL,
    day_start INT NOT NULL,
    
    personality_traits TEXT,
    element VARCHAR(10),
    quality VARCHAR(20),
    polarity VARCHAR(15),
    ruling_planet VARCHAR(20),
    spirit_color VARCHAR(20),
    lucky_gem VARCHAR(50),
    flower VARCHAR(50),
    best_matches TEXT,
    challenging_matches TEXT
);

INSERT INTO celtic_zodiac (zodiac_name, month_start, day_start, personality_traits, element, quality, polarity, ruling_planet, spirit_color, lucky_gem, flower, best_matches, challenging_matches) VALUES
('Willow 🌿', 2, 21, 'Intuitive, adaptable, and sensitive. 🌊', 'Water 🜄', 'Intuitive 🌌', 'Negative (-)', 'Moon ☾', 'Silver 🩶', 'Moonstone 🌙', 'Willow Flower 🌿', 'Ash 🌳, Reed 🌾, Rowan 🌲', 'Oak 🌳, Elder 🌳'),
('Ash 🌳', 3, 21, 'Strong, wise, and resilient. 💪', 'Water 🜄', 'Visionary 🔮', 'Positive (+)', 'Neptune ♆', 'Blue 💙', 'Amethyst 💜', 'Water Lily 🌸', 'Willow 🌿, Birch 🌳, Rowan 🌲', 'Vine 🍇, Yew 🌲'),
('Oak 🌳', 4, 20, 'Strong, dependable, and wise. 🦉', 'Earth 🜃', 'Stabilizer ⚖️', 'Positive (+)', 'Jupiter ♃', 'Gold ⭐', 'Sapphire 💙', 'Oak Blossom 🌳', 'Hawthorn 🌸, Birch 🌳, Reed 🌾', 'Rowan 🌲, Elder 🌳'),
('Hawthorn 🌸', 5, 13, 'Creative, imaginative, and sensitive. 🎨', 'Fire 🜂', 'Enchanter ✨', 'Positive (+)', 'Mars ♂', 'Pink 🩷', 'Topaz 💛', 'Hawthorn Blossom 🌼', 'Oak 🌳, Vine 🍇, Rowan 🌲', 'Yew 🌲, Reed 🌾'),
('Vine 🍇', 7, 8, 'Passionate, artistic, and expressive. 🎭', 'Earth 🜃', 'Harmonizer 🎶', 'Negative (-)', 'Venus ♀', 'Purple 💜', 'Emerald 💚', 'Vine Flower 🍇', 'Ash 🌳, Elder 🌳, Hawthorn 🌸', ''),
('Reed 🌾', 8, 5, 'Flexible, adaptable, and resourceful. 🔄', 'Water 🜄', 'Secretive 🤫', 'Negative (-)', 'Pluto ♇', 'Black 🖤', 'Obsidian ⚫', 'Reed Grass 🌾', 'Willow 🌿, Oak 🌳, Birch 🌳', 'Willow 🌿, Rowan 🌲'),
('Elder 🌼', 9, 2, 'Intuitive, wise, and protective. 🛡️', 'Water 🜄', 'Wise 📚', 'Negative (-)', 'Saturn ♄', 'White 🤍', 'Jet ⚫', 'Elder Flower 🌼', 'Vine 🍇, Yew 🌲, Rowan 🌲', 'Oak 🌳, Willow 🌿'),
('Rowan 🍒', 10, 29, 'Brave, adventurous, and confident. 🦁', 'Fire 🜂', 'Thinker 💭', 'Negative (-)', 'Uranus ♅', 'Green', 'Garnet ❤️', 'Snowdrop ❄️', 'Ash 🌳, Hawthorn 🌸, Elder 🌳', 'Oak 🌳, Vine 🍇'),
('Birch 🌳', 11, 25, 'New beginnings, growth, and renewal. 🌱', 'Air 🜁', 'Visionary 🌠', 'Positive (+)', 'Sun ☉', 'White 🤍', 'Quartz 🔮', 'Dandelion 🌼', 'Ash 🌳, Oak 🌳, Reed 🌾', 'Willow 🌿, Yew 🌲'),
('Yew 🌲', 12, 24, 'Mysterious, transformative, and deep. 🌌', 'Earth 🜃', 'Transformative 🔄', 'Negative (-)', 'Pluto ♇', 'Black 🖤', 'Onyx ⚫', 'Yew Blossom 🌲', 'Elder 🌳, Reed 🌾, Rowan 🌲', 'Hawthorn 🌸, Birch 🌳');


-- --------------------------------------------------------------------
-- 4. Chinese Zodiac Table (Year-based, moved to DB)
-- --------------------------------------------------------------------
CREATE TABLE chinese_zodiac (
    year_index INT NOT NULL PRIMARY KEY, 
    zodiac_name VARCHAR(50) NOT NULL,
    
    personality_traits TEXT,
    element VARCHAR(10),
    polarity VARCHAR(15), 
    ruling_planet VARCHAR(20),
    spirit_color VARCHAR(20),
    lucky_gem VARCHAR(50),
    flower VARCHAR(50),
    best_matches TEXT,
    challenging_matches TEXT
);

INSERT INTO chinese_zodiac (year_index, zodiac_name, personality_traits, element, polarity, ruling_planet, spirit_color, lucky_gem, flower, best_matches, challenging_matches) VALUES
(0, 'Rat 🐀', 'Quick-witted, charming, and sociable. 😄', 'Water 💧', 'Yin ⚫ ', 'Mercury ☿', 'Blue 💙', 'Garnet 💎', 'Lily 🌸', 'Ox 🐂, Dragon 🐉, Monkey 🐵', 'Horse 🐎, Rabbit 🐇'),
(1, 'Ox 🐂', 'Diligent, dependable, and strong. 💪', 'Earth 🪨', 'Yin ⚫ ', 'Saturn ♄', 'Yellow ⭐', 'Aquamarine 💧', 'Tulip 🌷', 'Rat 🐀, Snake 🐍, Rooster 🐓', 'Goat 🐐, Tiger 🐅'),
(2, 'Tiger 🐅', 'Brave, competitive, and unpredictable. 🐅', 'Wood 🪵', 'Yang ⚪', 'Jupiter ♃', 'Green 💚', 'Sapphire 💙', 'Plum Blossom 🌼', 'Horse 🐎, Dog 🐕, Pig 🐖', 'Ox 🐂, Monkey 🐵'),
(3, 'Rabbit 🐇', 'Gentle, quiet, and compassionate. 🌸', 'Wood 🪵', 'Yin ⚫ ', 'Venus ♀', 'Pink 🩷', 'Jade 💚', 'Jasmine 🌼', 'Goat 🐐, Dog 🐕, Pig 🐖', 'Rooster 🐓, Rat 🐀'),
(4, 'Dragon 🐉', 'Confident, intelligent, and enthusiastic. 🌟', 'Earth 🪨', 'Yang ⚪', 'Mars ♂', 'Red ❤️', 'Amethyst 💜', 'Peony 🌸', 'Rat 🐀, Monkey 🐵, Rooster 🐓', 'Dog 🐕, Rabbit 🐇'),
(5, 'Snake 🐍', 'Wise, discreet, and intuitive. 🧠', 'Fire 🔥', 'Yin ⚫ ', 'Saturn ♄', 'Black 🖤', 'Topaz 💛', 'Orchid 🌺', 'Ox 🐂, Rooster 🐓, Dragon 🐉', 'Pig 🐖, Tiger 🐅'),
(6, 'Horse 🐎', 'Energetic, independent, and free-spirited. 🌈', 'Fire 🔥', 'Yang ⚪', 'Sun ☉', 'Gold 💛', 'Ruby ❤️', 'Marigold 🌼', 'Tiger 🐅, Goat 🐐, Dog 🐕', 'Rat 🐀, Ox 🐂'),
(7, 'Goat 🐐', 'Creative, gentle, and compassionate. 🎨', 'Earth 🪨', 'Yin ⚫ ', 'Moon ☾', 'White 🤍', 'Emerald 💚', 'Carnation 🌸', 'Rabbit 🐇, Horse 🐎, Pig 🐖', 'Ox 🐂, Tiger 🐅'),
(8, 'Monkey 🐵', 'Clever, curious, and mischievous. 🐵', 'Metal 🪙', 'Yang ⚪', 'Mercury ☿', 'Silver 🩶', 'Peridot 💚', 'Chrysanthemum 🌼', 'Rat 🐀, Dragon 🐉, Snake 🐍', 'Tiger 🐅, Pig 🐖'),
(9, 'Rooster 🐓', 'Observant, hardworking, and courageous. 🦅', 'Metal 🪙', 'Yin ⚫ ', 'Venus ♀', 'Orange 🧡', 'Diamond 💎', 'Gladiolus 🌼', 'Ox 🐂, Snake 🐍, Dragon 🐉', 'Rabbit 🐇, Dog 🐕'),
(10, 'Dog 🐕', 'Loyal, honest, and friendly. 🤝', 'Earth 🪨', 'Yang ⚪', 'Saturn ♄', 'Brown 🤎', 'Opal 🌈', 'Rose 🌹', 'Tiger 🐅, Rabbit 🐇, Horse 🐎', 'Dragon 🐉, Rooster 🐓'),
(11, 'Pig 🐖', 'Generous, compassionate, and easy-going. 🌼', 'Water 💧', 'Yin ⚫ ', 'Jupiter ♃', 'Purple 💜', 'Aquamarine 💧', 'Lotus 🪷', 'Rabbit 🐇, Goat 🐐, Tiger 🐅', 'Monkey 🐵, Snake 🐍');


-- --------------------------------------------------------------------
-- 5. Mayan Tzolkin Zodiac Table
-- --------------------------------------------------------------------
-- Mayan Zodiac Table (Revised for 9 parameters)
DROP TABLE IF EXISTS mayan_tzolkin_zodiac;

CREATE TABLE mayan_tzolkin_zodiac (
    zodiac_name VARCHAR(50) NOT NULL PRIMARY KEY,
    
    -- Date lookup columns (Kept for Java logic)
    month_start INT NOT NULL,
    day_start INT NOT NULL,

    ruling_deity VARCHAR(50),
    archetype_animal VARCHAR(50), -- NEW PARAMETER 
    mayan_element VARCHAR(20),
    direction VARCHAR(20),
    color VARCHAR(20),
    keywords VARCHAR(255),
    shadow_aspect VARCHAR(255),   -- NEW PARAMETER
    best_matches VARCHAR(255)     -- NEW PARAMETER
);

-- Insertion Statements for the 20 Tzolkin Day Signs (Nahuales)
-- Data has been expanded to fill the new columns.
INSERT INTO mayan_tzolkin_zodiac (
    zodiac_name, month_start, day_start, 
    ruling_deity, archetype_animal, mayan_element, direction, color, 
    keywords, shadow_aspect, best_matches
) VALUES
('Imix (Dragon) 🐉', 5, 2, 'Ixbalanqué 🐆', 'Crocodile/Earth', 'Water 💧', 'East 🌅', 'Red ❤️', 
    'New Beginnings, Instinct, Primal energy. 🌱', 'Impatience, self-absorption.', 'Ix, Chikchan, Kimi'),

('Ik (Wind) 🌬️', 5, 22, 'Heart of Heaven ✨', 'Wind/Breath', 'Air 💨', 'North 🏔️', 'White 🤍', 
    'Spirit, Communication, Movement, Life force. 💬', 'Inconsistency, lack of focus.', 'Manik, Eb, K’ib'),

('Akbal (Night) 🌙', 6, 11, 'Xbalanqué 🌑', 'Night/Darkness', 'Earth 🌎', 'West 🌆', 'Blue 💙', 
    'Dreams, Mystery, Introspection, Abundance. 🤫', 'Fear, self-doubt, isolation.', 'Lamat, Muluk, Etznab'),

('K''at (Net) 🕸️', 7, 1, 'Ixquic 🩸', 'Net/Lizard', 'Fire 🔥', 'South 🏝️', 'Yellow 💛', 
    'Abundance, Netting, Patience, Organization. 🧺', 'Getting caught, dependency.', 'Men, Etznab, Ik'),

('Kan (Serpent) 🐍', 7, 21, 'K''iche'' 👑', 'Maize/Seed', 'Fire 🔥', 'Red ❤️', 'East 🌅', 
    'Vitality, Growth, Wisdom, Self-generation. ⚡', 'Obsession, sexual energy run wild.', 'Cimi, Chicchan, Ben'),

('Chikchan (Serpent) 🌌', 8, 10, 'Camé 🪦', 'Celestial Serpent', 'Earth 🌎', 'White 🤍', 'North 🏔️', 
    'Rebirth, Acceptance, Transcendence, Letting go. 🦋', 'Fear of change, hidden emotions.', 'Kimi, Ik, Men'),

('Manik (Deer) 🦌', 8, 30, 'Hunahpú 🌽', 'Deer/Hand', 'Earth 🌎', 'Blue 💙', 'West 🌆', 
    'Willpower, Healing, Hand of God, Ritual. 🙏', 'Need to control, dependency.', 'Akbal, Lamat, Eb'),

('Lamat (Star) ⭐', 9, 19, 'Xbalanqué 🐆', 'Star/Rabbit', 'Water 💧', 'Yellow 💛', 'South 🏝️', 
    'Fertility, Art, Harmony, Cosmic seed. 🌌', 'Fear of failure, self-imposed limitation.', 'K''at, Muluk, Etznab'),

('Muluk (Water) 🌊', 10, 9, 'Sun God ☀️', 'Water/Moon', 'Water 💧', 'Red ❤️', 'East 🌅', 
    'Emotion, Cleansing, The Moon, Ancestral memory. 🌕', 'Victimhood, emotional volatility.', 'Ok, Ahau, Imix'),

('Ok (Dog) 🐕', 10, 29, 'Heart of Heaven ✨', 'Dog', 'Earth 🌎', 'White 🤍', 'North 🏔️', 
    'Loyalty, Guidance, Companionship, Heart. 🐾', 'Stubbornness, blind obedience.', 'Chuen, Cimi, K''ib'),

('Chuen (Monkey) 🐒', 11, 18, 'Ixbalanqué 🐆', 'Monkey/Artisan', 'Air 💨', 'Blue 💙', 'West 🌆', 
    'Creativity, Joy, Artist, Spontaneity. 🎨', 'Gossip, trickery, emotional immaturity.', 'Eb, Etznab, Ahau'),

('Eb (Road) 🛣️', 12, 8, 'Ixquic 🩸', 'Road/Grass', 'Air 💨', 'Yellow 💛', 'South 🏝️', 
    'Journeys, Endurance, Human destiny, Grass. 🌾', 'Lack of purpose, feeling lost.', 'Ben, K''at, Kan'),

('Ben (Reed) 🌱', 12, 28, 'K''iche'' 👑', 'Reed/Stalk', 'Air 💨', 'Red ❤️', 'East 🌅', 
    'Growth, Authority, Pillar of Heaven, Direction. ⬆️', 'Arrogance, rigidity, excessive ambition.', 'Ix, Men, Cib'),

('Ix (Jaguar) 🐆', 1, 17, 'Xbalanqué 🌑', 'Jaguar/Shaman', 'Earth 🌎', 'White 🤍', 'North 🏔️', 
    'Magic, Integrity, Shamanic vision, Night. 🔮', 'Suspicion, power abuse, self-isolation.', 'Cimi, Akbal, Lamat'),

('Men (Eagle) 🦅', 2, 6, 'Ixquic 🩸', 'Eagle', 'Air 💨', 'Blue 💙', 'West 🌆', 
    'Vision, Ambition, Hope, Consciousness. 👀', 'Coldness, over-intellectualizing, greed.', 'Ik, Akbal, Eb'),

('Cib (Owl) 🦉', 2, 26, 'Camé 🪦', 'Owl/Vulture', 'Water 💧', 'Yellow 💛', 'South 🏝️', 
    'Wisdom, Forgiveness, Inner fire, Stored knowledge. 🧠', 'Self-criticism, self-sabotage.', 'Kan, Muluk, Ok'),

('Caban (Earth) 🌍', 3, 18, 'Hunahpú 🌽', 'Earthquake/Earth', 'Earth 🌎', 'Red ❤️', 'East 🌅', 
    'Intellect, Harmony, Evolution, Rhythmic force. 🔄', 'Dogmatism, mental rigidity, chaos.', 'Imix, Ik, Men'),

('Etznab (Flint) 🔪', 4, 7, 'Xbalanqué 🌑', 'Flint/Knife', 'Air 💨', 'White 🤍', 'North 🏔️', 
    'Sacrifice, Purity, Truth, Razor edge. 🛡️', 'Conflict, poor judgment, recklessness.', 'Lamat, Ok, Chuen'),

('Cauac (Storm) ⛈️', 4, 27, 'K''iche'' 👑', 'Storm/Rain', 'Fire 🔥', 'Blue 💙', 'West 🌆', 
    'Transformation, Rain, Cleaning, Sacred lightning. ⛈️', 'Suppression of emotion, self-destruction.', 'Manik, Ben, Ix'),

('Ahau (Sun) ☀️', 5, 17, 'Sun God 🌞', 'Lord/Sun', 'Fire 🔥', 'Yellow 💛', 'South 🏝️', 
    'Mastery, Light, Universal consciousness, Love. 👑', 'Ego, false authority, delusion.', 'Cib, Muluk, Ok');