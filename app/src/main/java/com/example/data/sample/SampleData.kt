package com.example.data.sample

import com.example.data.model.Destination
import com.example.data.model.FestivalEvent
import com.example.data.model.NearbyService
import com.example.data.model.PilgrimageRoute
import com.example.data.model.ServiceType
import com.example.data.model.Tradition

object SampleData {

    val destinations: List<Destination> = listOf(
        Destination(
            id = "varanasi",
            name = "Varanasi (Kashi Vishwanath & Ganga Ghats)",
            nativeName = "काशी विश्वनाथ",
            tradition = Tradition.HINDUISM,
            city = "Varanasi",
            state = "Uttar Pradesh",
            latitude = 25.3109,
            longitude = 83.0107,
            shortDescription = "One of the world's oldest continuously inhabited sacred cities along the holy River Ganga.",
            about = "Varanasi, or Kashi, is revered as the spiritual capital of India. Located on the banks of the sacred River Ganga, it is famous for its 84 stone ghats, sunrise boat journeys, evening Ganga Aarti ceremonies, and the revered Kashi Vishwanath Temple corridor.",
            history = "Dating back to the 11th century BCE according to archaeological evidence, Varanasi is mentioned extensively in the Rigveda, Skanda Purana, and Buddhist Jatakas. Adi Shankaracharya visited in the 8th century, establishing philosophical discourses.",
            culturalSignificance = "A paramount pilgrimage site for liberation (Moksha) and philosophical contemplation. The evening Ganga Aarti at Dashashwamedh Ghat is an ethereal collective spiritual ritual of light, chanting, and gratitude.",
            architecture = "Nagara style temple spires, ancient riverside havelis, stone paved river ghats, and the modern expansive Kashi Vishwanath Corridor.",
            visitorGuidelines = "Please remove footwear at temple entrances. Photography is prohibited inside the inner sanctum. Head coverings are recommended.",
            bestTimeToVisit = "October to March (Pleasant weather and winter sunrise river views)",
            suggestedDurationHours = 8.0,
            rating = 4.9,
            reviewCount = 14200,
            imageUrl = "https://images.unsplash.com/photo-1561361513-2d000a50f0dc?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Holy Ghats", "Ganga Aarti", "Ancient History", "River Boat Ride", "Temple Corridor"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "Free (Special Sugam Darshan passes available)",
            dressingGuidelines = "Traditional modest clothing; shoulders and knees must be covered.",
            nearbyHotels = listOf(
                NearbyService("Kashi Vishwanath Guest House", ServiceType.HOTEL, "250 m", 4.7, "Near Dashashwamedh Ghat", "Clean rooms, elevator, satvik dining"),
                NearbyService("BrijRama Palace Heritage", ServiceType.HOTEL, "400 m", 4.9, "Darbhanga Ghat", "River-view heritage stay with private boat transfer"),
                NearbyService("Ganga View Dharmashala", ServiceType.HOTEL, "600 m", 4.5, "Godowlia Chowk", "Affordable pilgrim lodging with wheelchair access")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Kashi Chat Bhandar", ServiceType.RESTAURANT, "300 m", 4.8, "Godowlia Crossing", "Iconic pure vegetarian Banarasi delicacies & tamatar chaat"),
                NearbyService("Shree Annapurna Satvik Dining", ServiceType.RESTAURANT, "450 m", 4.6, "Vishwanath Gali", "Strict satvik thali prepared with pure ghee")
            ),
            nearbyServices = listOf(
                NearbyService("Banaras Hindu University Hospital (SS)", ServiceType.HOSPITAL, "3.5 km", 4.7, "BHU Campus", "24x7 Multi-specialty emergency trauma care"),
                NearbyService("State Bank of India 24/7 ATM", ServiceType.ATM, "150 m", 4.4, "Godowlia Road", "Cash withdrawal & foreign exchange support"),
                NearbyService("Varanasi Cantt Railway Station", ServiceType.TRANSIT, "4.2 km", 4.6, "Cantt", "Main rail junction with battery buggy services")
            ),
            faqs = listOf(
                "When is the evening Ganga Aarti performed?" to "Daily between 6:30 PM and 7:30 PM at Dashashwamedh Ghat.",
                "Is wheelchair assistance available at the temple corridor?" to "Yes, battery operated carts and wheelchairs are available at Gate 4.",
                "Can non-Hindus visit the Ghats and Corridor?" to "Yes, all ghats, public areas, and the cultural corridor welcome visitors of all faiths."
            )
        ),
        Destination(
            id = "golden_temple",
            name = "The Golden Temple (Sri Harmandir Sahib)",
            nativeName = "ਸ੍ਰੀ ਹਰਿਮੰਦਰ ਸਾਹਿਬ",
            tradition = Tradition.SIKHISM,
            city = "Amritsar",
            state = "Punjab",
            latitude = 31.6200,
            longitude = 74.8765,
            shortDescription = "The holiest Gurudwara of Sikhism, open to people of all faiths, featuring the sacred Amrit Sarovar.",
            about = "Sri Harmandir Sahib (meaning 'Abode of God') is the spiritual center of Sikhism. Built on a lower level than surrounding land to symbolize humility, the shrine has four entrances facing all four cardinal directions, signifying an open welcome to all humanity regardless of caste, creed, or faith.",
            history = "Conceived by Guru Amar Das Ji and founded in 1577 by Guru Ram Das Ji, who excavated the sacred pool. The foundation stone was laid by Sufi saint Hazrat Mian Mir in 1589 at the invitation of Guru Arjan Dev Ji.",
            culturalSignificance = "Represents universal brotherhood, spiritual equality, and selfless service (Seva). The world's largest free community kitchen (Guru Ka Langar) feeds over 100,000 pilgrims daily.",
            architecture = "Exquisite Indo-Islamic Sikh architecture adorned with real gold leaf plating, marble inlay panels (Pietra Dura), and gold-embossed floral murals surrounded by the holy Amrit Sarovar.",
            visitorGuidelines = "Head must be covered with a scarf/rumal at all times. Shoes and socks must be deposited at the cloakroom. Wash feet in the cleansing pool before entering.",
            bestTimeToVisit = "November to March (Cool, serene mornings and illuminated evenings)",
            suggestedDurationHours = 5.0,
            rating = 5.0,
            reviewCount = 28900,
            imageUrl = "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Amrit Sarovar", "Langar Seva", "Peaceful Hymns", "Golden Architecture", "Universal Brotherhood"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "Free to all. Free meals at Langar.",
            dressingGuidelines = "Cover head with scarf, modest clothes, barefoot inside complex.",
            nearbyHotels = listOf(
                NearbyService("Sri Guru Ramdas Niwas", ServiceType.HOTEL, "100 m", 4.8, "Heritage Street", "Gurudwara guest accommodation with modern clean rooms"),
                NearbyService("Hyatt Regency Amritsar", ServiceType.HOTEL, "4.0 km", 4.9, "MBM Farms", "Luxury comfortable stay with shuttle service"),
                NearbyService("Hotel Sarovar Heritage", ServiceType.HOTEL, "350 m", 4.6, "Clock Tower Chowk", "Walking distance family hotel with elevator")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Guru Ka Langar (24/7)", ServiceType.RESTAURANT, "0 m", 5.0, "Inside Complex", "Sacred free community meal prepared with devotion"),
                NearbyService("Bhai Kulwant Singh Kulchian", ServiceType.RESTAURANT, "400 m", 4.9, "Near Town Hall", "Authentic crispy Amritsari kulcha and lassi"),
                NearbyService("Kesar Da Dhaba", ServiceType.RESTAURANT, "800 m", 4.7, "Chowk Passian", "Historic 1916 pure vegetarian Punjabi thali")
            ),
            nearbyServices = listOf(
                NearbyService("Civil Hospital Amritsar", ServiceType.HOSPITAL, "2.2 km", 4.5, "Majitha Road", "Government 24-hr emergency medical services"),
                NearbyService("Punjab National Bank ATM", ServiceType.ATM, "120 m", 4.6, "Heritage Walkway", "Multi-currency international ATM"),
                NearbyService("Amritsar Junction Railway Station", ServiceType.TRANSIT, "2.8 km", 4.7, "Grand Trunk Rd", "Free SGPC bus service to Golden Temple")
            ),
            faqs = listOf(
                "Is Langar open to everyone?" to "Yes, Langar is served 24/7 to all people without distinction.",
                "Can I borrow a head scarf there?" to "Yes, clean head coverings are provided free of charge at all entrance gates.",
                "Are wheelchairs permitted?" to "Wheelchairs and volunteer helpers are available at the entrance."
            )
        ),
        Destination(
            id = "ajmer_sharif",
            name = "Ajmer Sharif Dargah",
            nativeName = "حضرت خواجہ غریب نواز",
            tradition = Tradition.ISLAM,
            city = "Ajmer",
            state = "Rajasthan",
            latitude = 26.4561,
            longitude = 74.6282,
            shortDescription = "The revered Sufi shrine of Khwaja Moinuddin Chishti (Gharib Nawaz), radiating peace and compassion.",
            about = "Ajmer Sharif is one of the most sacred Sufi shrines in South Asia. Dedicated to the 13th-century Sufi saint Hazrat Khwaja Moinuddin Chishti, renowned as 'Gharib Nawaz' (Benefactor of the Poor), the shrine draws devotees of all religious faiths who come seeking peace, blessings, and spiritual solace.",
            history = "Khwaja Moinuddin Chishti settled in Ajmer in 1192 CE, preaching peace, universal love, and devotion to humanity. The shrine's grand silver gates and courtyards were embellished by Mughal Emperors Akbar, Jahangir, and Shah Jahan.",
            culturalSignificance = "A beacon of syncretic spiritual harmony where Hindus, Muslims, Sikhs, and Christians tie sacred red prayer threads (Dhaga) at the marble screens and listen to devotional Qawwali music.",
            architecture = "Mughal and Indo-Islamic marble architecture featuring the grand Buland Darwaza, the silver-domed inner sanctum, Nizam Gate, and the historic giant cauldrons (Degs).",
            visitorGuidelines = "Cover head with a cap, scarf, or cloth. Modest clothing is required. Avoid carrying large baggage inside the narrow inner courtyards.",
            bestTimeToVisit = "October to March (Pleasant weather; annual Urs festival occurs in Rajab)",
            suggestedDurationHours = 4.0,
            rating = 4.8,
            reviewCount = 18400,
            imageUrl = "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Sufi Harmony", "Qawwali Music", "Sacred Cauldron", "Blessing Thread", "Gharib Nawaz"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "Free entry",
            dressingGuidelines = "Head covering compulsory; full sleeves and modest pants/salwar.",
            nearbyHotels = listOf(
                NearbyService("Dargah Committee Rest House", ServiceType.HOTEL, "200 m", 4.5, "Dargah Bazar", "Pilgrim lodging with family suites and security"),
                NearbyService("The Royal Melange Beacon", ServiceType.HOTEL, "1.8 km", 4.7, "Jaipur Road", "Modern luxury hotel with tranquil ambiance")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Tabarruk / Niaz Deg Distribution", ServiceType.RESTAURANT, "50 m", 4.9, "Inner Chowk", "Sacred sweet saffron rice offering prepared in ancient cauldrons"),
                NearbyService("Mango Masala Vegetarian", ServiceType.RESTAURANT, "1.5 km", 4.6, "Kutchery Road", "Pure vegetarian and multi-cuisine clean dining")
            ),
            nearbyServices = listOf(
                NearbyService("Jawaharlal Nehru Medical College Hospital", ServiceType.HOSPITAL, "2.0 km", 4.6, "Kala Bagh", "Premier tertiary government hospital"),
                NearbyService("Ajmer Junction Railway Station", ServiceType.TRANSIT, "1.4 km", 4.7, "Station Rd", "Frequent express trains connecting Delhi, Mumbai, and Jaipur")
            ),
            faqs = listOf(
                "When can I hear Qawwali music?" to "Daily after evening Maghrib prayers in the Mehfil Khana courtyard.",
                "Can people of all religions visit?" to "Yes, Gharib Nawaz shrine warmly embraces people of every faith and background."
            )
        ),
        Destination(
            id = "bodh_gaya",
            name = "Mahabodhi Temple Complex",
            nativeName = "महाबोधि मंदिर",
            tradition = Tradition.BUDDHISM,
            city = "Bodh Gaya",
            state = "Bihar",
            latitude = 24.6959,
            longitude = 84.9914,
            shortDescription = "UNESCO World Heritage Site where Siddhartha Gautama attained supreme Enlightenment under the Bodhi Tree.",
            about = "The Mahabodhi Temple is the most sacred pilgrimage destination in Buddhism. It marks the exact location where Prince Siddhartha Gautama achieved Enlightenment (Bodhi) around 588 BCE and became the Buddha. The complex houses the direct descendant of the original Bodhi Tree and the Diamond Throne (Vajrasana).",
            history = "First shrine built by Emperor Ashoka the Great around 260 BCE. The present brick temple dates back to the 5th-6th century Gupta period and stands as one of the earliest brick structures surviving in eastern India.",
            culturalSignificance = "The birthplace of Buddhist philosophy. Monks and practitioners from Sri Lanka, Tibet, Thailand, Japan, Myanmar, and worldwide gather for meditation, chanting, and circumambulation.",
            architecture = "Magnificent 55-meter grand pyramidal spire (Shikhara) surrounded by four smaller spires, ancient Ashokan stone railings (Vedika), and fine stucco carvings.",
            visitorGuidelines = "Maintain quiet contemplation. Mobile phones and cameras must be deposited at the outer security locker before entering the meditation park.",
            bestTimeToVisit = "November to February (Cool meditative season and international Monlam prayer festivals)",
            suggestedDurationHours = 6.0,
            rating = 4.9,
            reviewCount = 11300,
            imageUrl = "https://images.unsplash.com/photo-1544717305-2782549b5136?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Bodhi Tree", "Vajrasana", "Meditation Gardens", "UNESCO Heritage", "Peaceful Chanting"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "Free entry (nominal fee for meditation mat locker)",
            dressingGuidelines = "Simple respectful clothing; modest white or neutral tones encouraged.",
            nearbyHotels = listOf(
                NearbyService("Maha Bodhi Society Guest House", ServiceType.HOTEL, "300 m", 4.7, "Main Temple Rd", "Peaceful Buddhist monastery lodging"),
                NearbyService("The Bodhi Palace Resort", ServiceType.HOTEL, "2.5 km", 4.8, "Gaya Road", "Serene luxury resort with meditation lawns")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Be Happy Cafe", ServiceType.RESTAURANT, "400 m", 4.8, "Kalachakra Ground", "Organic vegetarian Italian & Tibetan cafe, great bakery"),
                NearbyService("Sujata Pure Veg Restaurant", ServiceType.RESTAURANT, "500 m", 4.6, "Temple Road", "Indian, Chinese & Satvik thalis")
            ),
            nearbyServices = listOf(
                NearbyService("Gaya International Airport", ServiceType.TRANSIT, "9.8 km", 4.6, "Gaya", "Direct seasonal flights to Southeast Asia and Delhi"),
                NearbyService("Anugrah Narayan Magadh Medical College", ServiceType.HOSPITAL, "12 km", 4.3, "Gaya", "Major referral hospital")
            ),
            faqs = listOf(
                "Can I meditate under the Bodhi Tree?" to "Yes, quiet meditation is open to all visitors in the tranquil gardens.",
                "Are electronic devices allowed inside?" to "Phones and cameras are securely kept in lockers at the entrance to preserve silence."
            )
        ),
        Destination(
            id = "bom_jesus",
            name = "Basilica of Bom Jesus & Old Goa",
            nativeName = "Basílica do Bom Jesus",
            tradition = Tradition.CHRISTIANITY,
            city = "Old Goa",
            state = "Goa",
            latitude = 15.5008,
            longitude = 73.9116,
            shortDescription = "UNESCO World Heritage Baroque landmark holding the sacred relics of St. Francis Xavier.",
            about = "The Basilica of Bom Jesus (meaning 'Good Jesus') is one of the oldest churches in India and a triumph of Portuguese Baroque architecture. Completed in 1605, it preserves the mortal remains of Saint Francis Xavier inside a magnificent silver casket crafted by 17th-century Florentine sculptors.",
            history = "Construction began in 1594 and was consecrated in 1605. It stands as a monument to the arrival and flourishing of Christianity in Asia. The sacred relics have drawn pilgrims from across the globe for over 400 years.",
            culturalSignificance = "Every ten years, the solemn Exposition of the Relics of St. Francis Xavier takes place, welcoming millions of international pilgrims of all communities.",
            architecture = "Exposed black basalt facade, Manueline and Renaissance ornamental motifs, Doric pillars, gilded wooden altars, and intricate paintings depicting biblical scenes.",
            visitorGuidelines = "Respectful silence inside the prayer chapel. Modest clothing covering shoulders and knees is mandatory. No sleeveless tops or short shorts.",
            bestTimeToVisit = "November to February (Pleasant coastal breezes; Feast of St. Francis on Dec 3)",
            suggestedDurationHours = 3.5,
            rating = 4.8,
            reviewCount = 9500,
            imageUrl = "https://images.unsplash.com/photo-1548013146-72479768bada?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Baroque Architecture", "St. Francis Xavier", "Old Goa Heritage", "UNESCO Landmark", "Historic Bells"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "Free entry",
            dressingGuidelines = "Modest church attire; shoulders and knees covered.",
            nearbyHotels = listOf(
                NearbyService("Old Goa Residency (GTDC)", ServiceType.HOTEL, "400 m", 4.4, "Old Goa Bypass", "Peaceful government hotel near heritage monuments"),
                NearbyService("The Postcard Velha", ServiceType.HOTEL, "4.2 km", 4.9, "Old Goa", "Intimate luxury boutique surrounded by spice hills")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Café Bodega Cultural Corner", ServiceType.RESTAURANT, "8.0 km", 4.7, "Altinho Panaji", "Fresh European and Goan vegetarian delicacies"),
                NearbyService("Navtara Pure Veg", ServiceType.RESTAURANT, "2.1 km", 4.5, "Corlim", "Crisp dosas, Goan vegetarian curries, and juices")
            ),
            nearbyServices = listOf(
                NearbyService("Goa Medical College Hospital (Bambolim)", ServiceType.HOSPITAL, "8.5 km", 4.8, "Bambolim", "Premier state medical hospital and trauma center"),
                NearbyService("Karmali Railway Station", ServiceType.TRANSIT, "2.6 km", 4.7, "Karmali", "Closest Konkan Railway station to Old Goa churches")
            ),
            faqs = listOf(
                "When is Sunday Mass held?" to "Mass is celebrated on Sundays at 8:00 AM (Konkani) and 9:15 AM (English).",
                "Can tourists walk to Se Cathedral nearby?" to "Yes, Se Cathedral is just 200 meters across the lush garden lawn."
            )
        ),
        Destination(
            id = "dilwara_temples",
            name = "Dilwara Jain Temples",
            nativeName = "देलवाड़ा जैन मंदिर",
            tradition = Tradition.JAINISM,
            city = "Mount Abu",
            state = "Rajasthan",
            latitude = 24.6046,
            longitude = 72.7232,
            shortDescription = "Pinnacle of world marble craftsmanship dedicated to Jain Tirthankaras amidst the Aravalli hills.",
            about = "The Dilwara Temples are globally renowned for their unparalleled, lace-like marble stone carvings. Built between the 11th and 13th centuries, this cluster of five marble temples is dedicated to the Jain Tirthankaras: Rishabhanatha, Neminatha, Parshvanatha, and Mahavira.",
            history = "Vimal Shah, minister of the Solanki rulers of Gujarat, built the Vimal Vasahi temple in 1031 CE. The Luna Vasahi temple was commissioned in 1230 CE by wealthy merchant brothers Vastupal and Tejpal.",
            culturalSignificance = "A sanctuary of Ahimsa (non-violence), deep spiritual purity, and austere devotion. The intricate carvings illustrate cosmic Jain philosophy and celestial dancers.",
            architecture = "Flawless white marble ceilings carved so thin they appear translucent, hanging pendant rosettes, ornamental toranas, and 52 sub-shrines lined with Tirthankara statues.",
            visitorGuidelines = "Leather items (belts, wallets, bags) are strictly prohibited. Photography inside the sanctum halls is not allowed to preserve sacred sanctity.",
            bestTimeToVisit = "September to March (Pleasant hill station climate)",
            suggestedDurationHours = 3.0,
            rating = 4.9,
            reviewCount = 7600,
            imageUrl = "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Intricate Marble", "Ahimsa Sanctuary", "Mount Abu Hills", "Tirthankaras", "Ancient Solanki Art"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = false,
            entryFee = "Free entry",
            dressingGuidelines = "No leather items; clean modest clothing; remove shoes at entrance.",
            nearbyHotels = listOf(
                NearbyService("Dilwara Jain Dharmashala", ServiceType.HOTEL, "150 m", 4.7, "Dilwara Road", "Pure Jain vegetarian stay with bhojanalaya"),
                NearbyService("WelcomHeritage Connaught House", ServiceType.HOTEL, "2.2 km", 4.8, "Rajendra Marg", "Historic cottage stay amidst English gardens")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Dilwara Jain Bhojanalaya", ServiceType.RESTAURANT, "100 m", 4.9, "Opposite Entrance", "Authentic Jain food served before sunset according to traditional rules"),
                NearbyService("Arbuda Pure Veg Restaurant", ServiceType.RESTAURANT, "2.5 km", 4.6, "Nakki Lake Market", "Multi-cuisine vegetarian with Gujarati thalis")
            ),
            nearbyServices = listOf(
                NearbyService("Global Hospital & Research Centre (Mount Abu)", ServiceType.HOSPITAL, "2.8 km", 4.8, "Delwara Rd", "Renowned multi-specialty charitable hospital"),
                NearbyService("Abu Road Railway Station", ServiceType.TRANSIT, "28 km", 4.5, "Abu Road", "Main rail gateway with taxi stands")
            ),
            faqs = listOf(
                "Are leather items allowed inside?" to "No, all leather items like belts and purses must be left outside.",
                "What are the visiting hours for non-Jains?" to "General tourist entry is permitted between 12:00 PM and 5:00 PM."
            )
        ),
        Destination(
            id = "shirdi_sai",
            name = "Shirdi Sai Baba Sansthan",
            nativeName = "श्री साईबाबा समाधी मंदिर",
            tradition = Tradition.INTERFAITH,
            city = "Shirdi",
            state = "Maharashtra",
            latitude = 19.7668,
            longitude = 74.4762,
            shortDescription = "World-famous interfaith shrine of Sai Baba, who taught 'Sabka Malik Ek' (One God for All).",
            about = "Shirdi is the sacred abode of Sai Baba, the 19th-century saint revered equally by Hindus, Muslims, Zoroastrians, and Christians. Baba lived in the humble mosque of Dwarkamai, teaching love, forgiveness, charity, inner peace, and devotion to God.",
            history = "Sai Baba arrived in Shirdi in the mid-19th century and resided there until his Mahasamadhi in 1918. He lit an eternal sacred fire (Dhuni) in Dwarkamai which has burned continuously for over a century.",
            culturalSignificance = "Embodies universal harmony and the oneness of all spiritual paths. The Sansthan runs one of the largest solar-powered Prasadalaya kitchens, serving over 50,000 pilgrims daily.",
            architecture = "Samadhi Mandir adorned with Italian marble and gold crowns, peaceful Dwarkamai mosque, Chavadi, and the green Lendi Gardens.",
            visitorGuidelines = "Tokens and VIP passes can be booked online via the official Sansthan portal to avoid long queues.",
            bestTimeToVisit = "July to March (Pleasant weather; Thursday is the special congregation day)",
            suggestedDurationHours = 6.0,
            rating = 4.9,
            reviewCount = 22100,
            imageUrl = "https://images.unsplash.com/photo-1544717305-2782549b5136?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Sabka Malik Ek", "Samadhi Mandir", "Dwarkamai", "Prasadalaya", "Universal Harmony"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "Free General Darshan (Paid passes available)",
            dressingGuidelines = "Respectful Indian or Western attire.",
            nearbyHotels = listOf(
                NearbyService("Shirdi Sansthan Bhakta Niwas (500 Rooms)", ServiceType.HOTEL, "800 m", 4.6, "Pimpalwadi Rd", "Clean subsidized pilgrim accommodations"),
                NearbyService("St Laurn The Spiritual Resort", ServiceType.HOTEL, "1.2 km", 4.8, "Rui Shiv Road", "Tranquil luxury resort with meditation center")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Shirdi Mega Prasadalaya (Solar Powered)", ServiceType.RESTAURANT, "1.0 km", 5.0, "Near Bhakta Niwas", "Clean, wholesome consecrated meal served for nominal ₹10"),
                NearbyService("Ahimsa The Vegan Cafe", ServiceType.RESTAURANT, "600 m", 4.7, "Pimpalwadi Road", "Satvik pure vegetarian South and North Indian cuisines")
            ),
            nearbyServices = listOf(
                NearbyService("Shri Saibaba Super Speciality Hospital", ServiceType.HOSPITAL, "1.5 km", 4.9, "Kopergaon Rd", "State-of-the-art charitable cardiac and emergency hospital"),
                NearbyService("Sainagar Shirdi Railway Station", ServiceType.TRANSIT, "2.8 km", 4.7, "Dhasane", "Direct trains to Mumbai, Pune, Delhi, Hyderabad")
            ),
            faqs = listOf(
                "Can senior citizens get fast-track darshan?" to "Yes, special senior citizen counters and battery carts are provided.",
                "Where is the sacred Udi distributed?" to "Sacred Udi ash from the eternal Dhuni is given at the temple counters."
            )
        ),
        Destination(
            id = "velankanni",
            name = "Basilica of Our Lady of Good Health",
            nativeName = "வேளாங்கண்ணி ஆரோக்கிய மாதா",
            tradition = Tradition.CHRISTIANITY,
            city = "Velankanni",
            state = "Tamil Nadu",
            latitude = 10.6806,
            longitude = 79.8499,
            shortDescription = "Known as the 'Lourdes of the East', a renowned coastal Marian pilgrimage shrine.",
            about = "Situated on the Coromandel Coast of the Bay of Bengal, the Basilica of Our Lady of Good Health is one of the most visited Christian shrines in India. Millions of devotees of all faiths travel here seeking healing and peace.",
            history = "Tradition records three miraculous apparitions of the Mother Mary and Christ child in the 16th and 17th centuries. Portuguese sailors saved from a shipwreck built the original chapel.",
            culturalSignificance = "A unique synthesis of Indian cultural customs with Catholic devotion, such as tonsuring of heads, offering metal replicas of healed organs, and carrying chariot processions.",
            architecture = "Neo-Gothic soaring white basilica with red tiled roofs, tall spires visible from the sea, and a magnificent underground crypt church.",
            visitorGuidelines = "Modest dress is required inside the basilica. Devotees often walk barefoot along the sacred prayer path.",
            bestTimeToVisit = "August to March (Annual Grand Feast runs from August 29 to September 8)",
            suggestedDurationHours = 4.5,
            rating = 4.8,
            reviewCount = 13500,
            imageUrl = "https://images.unsplash.com/photo-1548013146-72479768bada?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Marian Shrine", "Coastal Basilica", "Healing Prayer", "Lourdes of East", "Multi-faith Pilgrims"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "Free entry",
            dressingGuidelines = "Modest clothing suitable for a holy place.",
            nearbyHotels = listOf(
                NearbyService("Church Guest House (Shrine Mega Complex)", ServiceType.HOTEL, "300 m", 4.5, "Main Shrine Road", "Subsidized rooms and cottages operated by the shrine"),
                NearbyService("MGM Silver Sands Beach Resort", ServiceType.HOTEL, "1.8 km", 4.7, "Velankanni Beach", "Comfortable beachfront family hotel")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Shrine Annai Pure Veg Restaurant", ServiceType.RESTAURANT, "200 m", 4.6, "Bus Stand Road", "South Indian vegetarian thalis, dosas, and fresh filter coffee"),
                NearbyService("Hotel Clinton Seafood & Veg", ServiceType.RESTAURANT, "600 m", 4.4, "Beach Road", "Chettinad and South Indian specialties")
            ),
            nearbyServices = listOf(
                NearbyService("Velankanni Railway Station", ServiceType.TRANSIT, "1.2 km", 4.6, "Main Station Rd", "Direct express trains to Chennai, Bangalore, and Ernakulam"),
                NearbyService("Our Lady of Health Shrine Hospital", ServiceType.HOSPITAL, "500 m", 4.7, "Nagapattinam Rd", "24-hour charitable medical center")
            ),
            faqs = listOf(
                "Are masses conducted in multiple languages?" to "Yes, daily masses are conducted in Tamil, English, Malayalam, Telugu, Kannada, and Hindi.",
                "How far is the beach from the church?" to "The beach is just 300 meters behind the shrine complex."
            )
        ),
        Destination(
            id = "lotus_temple",
            name = "The Lotus Temple (Bahá'í House of Worship)",
            nativeName = "लोटस टेम्पल",
            tradition = Tradition.BAHAI,
            city = "New Delhi",
            state = "Delhi",
            latitude = 28.5535,
            longitude = 77.2588,
            shortDescription = "Iconic flower-shaped architectural marvel open to people of all religions for silent prayer and meditation.",
            about = "The Lotus Temple in New Delhi is a Bahá'í House of Worship renowned for its striking lotus flower architecture. Embodying the Bahá'í principle of the oneness of religion and humanity, it has no idols, pictures, or sermons — only silent reflection and readings from sacred scriptures of all global faiths.",
            history = "Designed by Iranian-Canadian architect Fariborz Sahba, it opened in December 1986 and has welcomed over 100 million visitors, making it one of the most visited buildings in the world.",
            culturalSignificance = "A global symbol of interfaith harmony, peace, and spiritual unity where visitors of Hindu, Muslim, Jewish, Christian, Buddhist, and all backgrounds sit side by side in silent meditation.",
            architecture = "27 free-standing petals made of pure Greek Penteli white marble, arranged in clusters of three to form nine doors opening onto a central hall seating 2,500 people, surrounded by nine serene ponds.",
            visitorGuidelines = "Absolute silence is maintained inside the prayer hall. Footwear must be deposited at the free token counter. No photographs inside the hall.",
            bestTimeToVisit = "October to March (Pleasant Delhi afternoons and sunset reflections over the ponds)",
            suggestedDurationHours = 2.5,
            rating = 4.8,
            reviewCount = 19800,
            imageUrl = "https://images.unsplash.com/photo-1587474260584-136574528ed5?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Lotus Architecture", "Silent Meditation", "Nine Ponds", "Universal Faith", "White Marble"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "Free entry",
            dressingGuidelines = "Smart casual, modest clothing.",
            nearbyHotels = listOf(
                NearbyService("Eros Hotel New Delhi", ServiceType.HOTEL, "1.5 km", 4.7, "Nehru Place", "5-star business and leisure hotel overlooking Lotus Temple"),
                NearbyService("The Orion Plaza", ServiceType.HOTEL, "2.0 km", 4.5, "Kalkaji", "Cozy boutique hotel with clean amenities")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Govinda's Pure Veg Restaurant", ServiceType.RESTAURANT, "1.8 km", 4.8, "ISKCON Complex", "Satvik pure vegetarian buffet and traditional Indian dishes"),
                NearbyService("Epicuria Food Mall", ServiceType.RESTAURANT, "1.2 km", 4.6, "Nehru Place Metro", "Wide variety of vegetarian and international cuisines")
            ),
            nearbyServices = listOf(
                NearbyService("Kalkaji Mandir Metro Station", ServiceType.TRANSIT, "500 m", 4.9, "Violet / Magenta Line", "Direct interchange metro connectivity across Delhi NCR"),
                NearbyService("Fortis Escorts Heart Institute", ServiceType.HOSPITAL, "3.5 km", 4.9, "Okhla Rd", "Renowned tertiary emergency medical center")
            ),
            faqs = listOf(
                "Is any specific religion preached inside?" to "No, the hall is purely for silent prayer and contemplation by followers of any faith.",
                "Is the temple closed on any day?" to "Yes, Lotus Temple is closed on Mondays."
            )
        ),
        Destination(
            id = "paradesi_synagogue",
            name = "Paradesi Synagogue & Jew Town",
            nativeName = "പരദേശി സിനഗോഗ്",
            tradition = Tradition.JUDAISM,
            city = "Kochi",
            state = "Kerala",
            latitude = 9.9579,
            longitude = 76.2594,
            shortDescription = "The oldest active synagogue in the Commonwealth, featuring hand-painted Chinese willow tiles and Belgian glass.",
            about = "The Paradesi Synagogue (meaning 'Foreigners' Synagogue') is located in the historic Mattancherry Jew Town of Kochi. Built in 1568 by Sephardic Jewish merchants who found refuge in Kerala under the protection of the Raja of Kochi, it stands as a testament to India's ancient tradition of religious tolerance.",
            history = "The Malabar and Cochin Jews lived in Kerala for over two millennia. In 1568, the Paradesi Synagogue was constructed adjacent to the Mattancherry Palace temple, reflecting centuries of peaceful coexistence.",
            culturalSignificance = "Houses priceless historic artifacts, including 4th-century copper plates granted by King Bhaskara Ravi Varma, ancient Torah scrolls crowned with gold and silver, and hand-woven oriental rugs.",
            architecture = "Unique blend of Kerala woodcraft and Sephardic architecture: 18th-century hand-painted blue-and-white porcelain floor tiles from Canton, sparkling Belgian glass chandeliers, and an ornamental brass pulpit.",
            visitorGuidelines = "Visitors enter barefoot. Shoulders and knees must be modestly covered. Photography is restricted inside the prayer sanctuary.",
            bestTimeToVisit = "September to March (Pleasant coastal winter; heritage spice walk in Jew Town)",
            suggestedDurationHours = 2.0,
            rating = 4.7,
            reviewCount = 5400,
            imageUrl = "https://images.unsplash.com/photo-1544717305-2782549b5136?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Ancient Jew Town", "Willow Porcelain Tiles", "Belgian Chandeliers", "Copper Charters", "Heritage Street"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "₹10 (Nominal heritage maintenance fee)",
            dressingGuidelines = "Modest dress; remove shoes before entering.",
            nearbyHotels = listOf(
                NearbyService("Brunton Boatyard (CGH Earth)", ServiceType.HOTEL, "3.5 km", 4.9, "Fort Kochi", "Colonial heritage luxury hotel by the Arabian Sea"),
                NearbyService("Mandalay Hall Heritage Hotel", ServiceType.HOTEL, "400 m", 4.8, "Jew Town", "Restored 200-year-old Jewish merchant home")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Mocha Art Cafe", ServiceType.RESTAURANT, "50 m", 4.8, "Synagogue Lane", "Heritage cafe serving spice teas, fresh salads, and desserts in a 16th-century warehouse"),
                NearbyService("Kayees Rahmathulla Cafe", ServiceType.RESTAURANT, "1.2 km", 4.7, "Mattancherry", "Historic Malabar cuisine famous across Kerala")
            ),
            nearbyServices = listOf(
                NearbyService("Ernakulam South Railway Junction", ServiceType.TRANSIT, "9.5 km", 4.7, "Ernakulam", "Main rail terminal with Ro-Ro water ferries to Mattancherry"),
                NearbyService("Cochin Port Trust Hospital", ServiceType.HOSPITAL, "4.0 km", 4.5, "Willingdon Island", "Full emergency medical support")
            ),
            faqs = listOf(
                "Is the synagogue closed on Saturdays?" to "Yes, closed on Saturdays for Shabbat, and on Jewish religious holidays.",
                "Can we shop for spices in Jew Town?" to "Yes, Jew Town Street is lined with antique shops, aromatic cardamom, and pepper traders."
            )
        ),
        Destination(
            id = "palitana_temples",
            name = "Palitana Shatrunjaya Maha-Tirth",
            nativeName = "પાલીતાણા શત્રુંજય તીર્થ",
            tradition = Tradition.JAINISM,
            city = "Palitana",
            state = "Gujarat",
            latitude = 21.5222,
            longitude = 71.8288,
            shortDescription = "The world's only mountain with over 860 white marble temples, the supreme pilgrimage of Jainism.",
            about = "Shatrunjaya Hill in Palitana is the most revered sacred pilgrimage site in Jainism. Over 863 exquisitely sculpted marble temples crown the hill. It is the sacred ground where 23 of the 24 Jain Tirthankaras meditated. Palitana is officially the world's first certified vegetarian city.",
            history = "Constructed over 900 years starting from the 11th century by devoted Jain merchant guilds. The main temple is dedicated to Lord Adinath (Rishabhanatha).",
            culturalSignificance = "The ultimate spiritual goal for Jains to achieve spiritual purification and liberation. No one is permitted to stay on the sacred mountain overnight.",
            architecture = "Entire mountain sanctified as a celestial city of gods (Tuk), with fortified enclosures, carved Torana gates, soaring spires, and mirror-polished marble floors.",
            visitorGuidelines = "Pilgrims climb approximately 3,500 stone steps. Doli (palanquin) services carried by four bearers are readily available for seniors and families.",
            bestTimeToVisit = "November to February (Cool early mornings; climb starts at 5:30 AM)",
            suggestedDurationHours = 6.0,
            rating = 4.9,
            reviewCount = 8800,
            imageUrl = "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=800&auto=format&fit=crop&q=80",
            tags = listOf("860 Marble Temples", "Shatrunjaya Mountain", "Adinatha", "Doli Palanquin", "Pure Vegetarian City"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = false,
            entryFee = "Free entry",
            dressingGuidelines = "Simple white/modest clothes; no leather; climb barefoot or in special socks.",
            nearbyHotels = listOf(
                NearbyService("Anandji Kalyanji Trust Dharmashala", ServiceType.HOTEL, "400 m", 4.8, "Taleti Road", "Spacious clean rooms with traditional bhojanalaya"),
                NearbyService("Sumeru Hotel (TCGL)", ServiceType.HOTEL, "1.5 km", 4.3, "Station Road", "Gujarat Tourism hotel with family rooms")
            ),
            nearbyRestaurants = listOf(
                NearbyService("Shatrunjaya Bhojanalaya", ServiceType.RESTAURANT, "200 m", 5.0, "Taleti Chowk", "Pure satvik Jain meals prepared strictly before sunset"),
                NearbyService("Jagruti Pure Veg Restaurant", ServiceType.RESTAURANT, "1.2 km", 4.5, "Main Bazar", "Gujarati thalis and fresh milk sweets")
            ),
            nearbyServices = listOf(
                NearbyService("Bhavnagar Civil Hospital", ServiceType.HOSPITAL, "50 km", 4.5, "Bhavnagar", "Major multi-specialty government trauma center"),
                NearbyService("Palitana Railway Station", ServiceType.TRANSIT, "2.0 km", 4.4, "Station Road", "Connecting trains to Ahmedabad and Bhavnagar")
            ),
            faqs = listOf(
                "Are palanquins (Dolis) available for elderly people?" to "Yes, registered Doli porters are available at the base of the hill (Taleti).",
                "Can we carry food up the hill?" to "Eating food while climbing the sacred hill is not permitted to maintain sanctity; only boiled water is carried."
            )
        ),
        Destination(
            id = "tirupati_balaji",
            name = "Tirupati Balaji (Tirumala Venkateswara)",
            nativeName = "తిరుపతి బాలాజీ",
            tradition = Tradition.HINDUISM,
            city = "Tirupati",
            state = "Andhra Pradesh",
            latitude = 13.6833,
            longitude = 79.3472,
            shortDescription = "The ancient and most-visited temple on the seven hills of Seshachalam, dedicated to Lord Venkateswara.",
            about = "Sri Venkateswara Swamy Temple in Tirumala is perched atop the sacred seven peaks of the Seshachalam Hills. It is one of the richest and most visited spiritual shrines in the world, dedicated to Lord Vishnu in the form of Balaji/Venkateswara.",
            history = "The temple has historical epigraphs dating from the Pallavas (9th century), Cholas (10th century), and received immense royal patronage and golden vimanas from Vijayanagara Emperor Sri Krishnadevaraya in the 16th century.",
            culturalSignificance = "Pilgrims offer their hair (Tonsuring) as a symbol of surrendering the ego. The consecrated Tirupati Laddu Prasadam is a world-famous GI-tagged sacred offering.",
            architecture = "Dravidian architectural masterpiece featuring the Ananda Nilayam (Golden Spire) over the sanctum sanctorum, carved stone pillared mandapams, and silver gateways.",
            visitorGuidelines = "Strict traditional dress code: Men must wear Dhoti/Kurta or Pyjama, Women must wear Saree or Salwar Kameez with Dupatta. Western clothes are not permitted in darshan queues.",
            bestTimeToVisit = "September to February (Pleasant cool weather in the hills; Brahmotsavam in Oct)",
            suggestedDurationHours = 7.0,
            rating = 4.9,
            reviewCount = 35000,
            imageUrl = "https://images.unsplash.com/photo-1561361513-2d000a50f0dc?w=800&auto=format&fit=crop&q=80",
            tags = listOf("Seven Sacred Hills", "Ananda Nilayam", "Tirupati Laddu", "Venkateswara", "Dravidian Temple"),
            isFamilyFriendly = true,
            isSeniorFriendly = true,
            isWheelchairAccessible = true,
            entryFee = "Free Sarvadarshan (Special Entry ₹300 booked online)",
            dressingGuidelines = "Traditional Indian attire mandatory for entering sanctum queues.",
            nearbyHotels = listOf(
                NearbyService("TTD Srinivasam Complex", ServiceType.HOTEL, "500 m", 4.6, "Opposite Tirupati Station", "Massive clean TTD guest house with online booking"),
                NearbyService("Fortune Select Grand Ridge", ServiceType.HOTEL, "3.5 km", 4.8, "Shilparamam", "5-star luxury stay with views of Tirumala hills")
            ),
            nearbyRestaurants = listOf(
                NearbyService("TTD Nitya Annadanam Complex", ServiceType.RESTAURANT, "200 m", 5.0, "Tirumala Hill", "Free hot satvik meals served to over 100,000 pilgrims daily"),
                NearbyService("Bhimas Deluxe Pure Veg", ServiceType.RESTAURANT, "800 m", 4.7, "Railway Station Rd", "Legendary South Indian tiffins and meals")
            ),
            nearbyServices = listOf(
                NearbyService("Sri Venkateswara Institute of Medical Sciences (SVIMS)", ServiceType.HOSPITAL, "4.0 km", 4.9, "Alipiri Rd", "Super-specialty university hospital"),
                NearbyService("Tirupati International Airport", ServiceType.TRANSIT, "14 km", 4.7, "Renigunta", "Daily flights to Hyderabad, Bangalore, Chennai, Delhi")
            ),
            faqs = listOf(
                "How can I book Special Entry ₹300 darshan tickets?" to "Tickets are released monthly on the official TTD website and app.",
                "Is transport available from the railway station to the hill?" to "Yes, electric TTD buses run continuously 24/7 up the ghat road from Tirupati to Tirumala."
            )
        )
    )

    val pilgrimageRoutes: List<PilgrimageRoute> = listOf(
        PilgrimageRoute(
            id = "buddhist_circuit",
            title = "Sacred Buddhist Footsteps Circuit",
            subtitle = "Bodh Gaya • Sarnath • Rajgir • Nalanda • Kushinagar",
            tradition = Tradition.BUDDHISM,
            startingPoint = "Bodh Gaya (Bihar)",
            endingPoint = "Kushinagar (Uttar Pradesh)",
            totalDistanceKm = 580,
            recommendedDays = 6,
            keyStops = listOf("Bodh Gaya (Enlightenment)", "Rajgir (Vulture's Peak)", "Nalanda (Ancient Monastery)", "Sarnath (First Sermon)", "Kushinagar (Mahaparinirvana)"),
            summary = "Retrace the sacred life events of the Buddha from the Bodhi tree of enlightenment to the Deer Park in Sarnath where the Wheel of Dhamma was set in motion.",
            highlight = "Sunrise meditation under the Bodhi tree and walking the quiet ruins of Nalanda Mahavihara.",
            imageUrl = "https://images.unsplash.com/photo-1544717305-2782549b5136?w=800&auto=format&fit=crop&q=80"
        ),
        PilgrimageRoute(
            id = "sufi_mystic_trail",
            title = "Sufi Mystics & Devotion Corridor",
            subtitle = "Delhi • Fatehpur Sikri • Ajmer • Nagaur",
            tradition = Tradition.ISLAM,
            startingPoint = "New Delhi",
            endingPoint = "Ajmer (Rajasthan)",
            totalDistanceKm = 420,
            recommendedDays = 4,
            keyStops = listOf("Hazrat Nizamuddin Dargah (Delhi)", "Salim Chishti Dargah (Fatehpur Sikri)", "Ajmer Sharif Dargah", "Tarkin Dargah (Nagaur)"),
            summary = "Experience the timeless Sufi tradition of love, tolerance, poetry, and syncretic cultural harmony across northern India.",
            highlight = "Live Thursday evening Qawwali sessions and tying prayers at the marble jali screens.",
            imageUrl = "https://images.unsplash.com/photo-1582510003544-4d00b7f74220?w=800&auto=format&fit=crop&q=80"
        ),
        PilgrimageRoute(
            id = "golden_triangle_spiritual",
            title = "Heritage & Sacred Crossings",
            subtitle = "Delhi • Mathura • Vrindavan • Agra • Jaipur",
            tradition = Tradition.INTERFAITH,
            startingPoint = "New Delhi",
            endingPoint = "Jaipur (Rajasthan)",
            totalDistanceKm = 480,
            recommendedDays = 5,
            keyStops = listOf("Lotus Temple & Jama Masjid (Delhi)", "Banke Bihari & Prem Mandir (Vrindavan)", "Fatehpur Sikri", "Govind Dev Ji Temple (Jaipur)"),
            summary = "A rich journey intertwining royal Mughal aesthetics, Krishna Bhakti shrines, and modern universal houses of prayer.",
            highlight = "Vrindavan Yamuna Aarti and early morning Govind Dev Ji Darshan.",
            imageUrl = "https://images.unsplash.com/photo-1587474260584-136574528ed5?w=800&auto=format&fit=crop&q=80"
        ),
        PilgrimageRoute(
            id = "panj_takht_punjab",
            title = "Sikh Heritage & Panj Takht Corridor",
            subtitle = "Amritsar • Anandpur Sahib • Damdama Sahib",
            tradition = Tradition.SIKHISM,
            startingPoint = "Amritsar (Punjab)",
            endingPoint = "Talwandi Sabo (Bathinda)",
            totalDistanceKm = 360,
            recommendedDays = 4,
            keyStops = listOf("Sri Harmandir Sahib & Akal Takht (Amritsar)", "Takht Sri Kesgarh Sahib (Anandpur Sahib)", "Virasat-e-Khalsa Museum", "Takht Sri Damdama Sahib"),
            summary = "Journey through the heartland of Punjab, discovering the founding places of the Khalsa and community service centers.",
            highlight = "Sacred Sarovar dips, Virasat-e-Khalsa cultural architecture, and boundless Langar Seva.",
            imageUrl = "https://images.unsplash.com/photo-1590050752117-238cb0fb12b1?w=800&auto=format&fit=crop&q=80"
        ),
        PilgrimageRoute(
            id = "jain_tirthankara_trail",
            title = "Ahimsa Sacred Jain Tirth Circuit",
            subtitle = "Mount Abu • Ranakpur • Palitana • Girnar",
            tradition = Tradition.JAINISM,
            startingPoint = "Mount Abu (Rajasthan)",
            endingPoint = "Palitana (Gujarat)",
            totalDistanceKm = 520,
            recommendedDays = 5,
            keyStops = listOf("Dilwara Temples (Mount Abu)", "Ranakpur Chaumukha Temple", "Palitana Shatrunjaya Hill", "Taranga Jain Tirth"),
            summary = "Discover marble poetry and supreme meditative sanctuaries in the serene mountains of Rajasthan and Gujarat.",
            highlight = "The 1,444 uniquely carved pillars of Ranakpur and sunrise ascent of Shatrunjaya Hill.",
            imageUrl = "https://images.unsplash.com/photo-1600585154340-be6161a56a0c?w=800&auto=format&fit=crop&q=80"
        ),
        PilgrimageRoute(
            id = "coastal_christian_heritage",
            title = "Coastal Heritage & Sacred Churches Trail",
            subtitle = "Old Goa • Kochi • Velankanni • Chennai",
            tradition = Tradition.CHRISTIANITY,
            startingPoint = "Old Goa",
            endingPoint = "Velankanni / Chennai (Tamil Nadu)",
            totalDistanceKm = 850,
            recommendedDays = 7,
            keyStops = listOf("Basilica of Bom Jesus (Goa)", "St. Francis Church (Kochi)", "Our Lady of Good Health (Velankanni)", "San Thome Cathedral (Chennai)"),
            summary = "Explore 500+ years of Christian history, Marian devotions, and ancient apostolic heritage along India's coastal lines.",
            highlight = "Historic organ chants in Old Goa and sunset beach prayers at Velankanni.",
            imageUrl = "https://images.unsplash.com/photo-1548013146-72479768bada?w=800&auto=format&fit=crop&q=80"
        )
    )

    val upcomingFestivals: List<FestivalEvent> = listOf(
        FestivalEvent(
            id = "dev_deepawali",
            name = "Dev Deepawali (Festival of Lights on the Ganges)",
            tradition = Tradition.HINDUISM,
            monthRange = "November (Kartik Purnima)",
            specificDate = "November 15, 2026",
            location = "Varanasi Ghats",
            state = "Uttar Pradesh",
            description = "A breathtaking spectacle where all 84 ghats of Varanasi are illuminated with over one million earthen oil lamps (diyas), welcoming the deities to bathe in the holy Ganges.",
            culturalSignificance = "Celebrates the victory of Lord Shiva over the demon Tripurasura. Millions of floating lamps transform the dark river into a golden celestial sea.",
            rituals = listOf("Lighting of oil lamps across all 84 ghats", "Maha Aarti at Dashashwamedh and Assi Ghats", "Laser cultural projection on Chet Singh Fort", "Sacred river boat processions"),
            tips = "Book boats at least 3 weeks in advance. Reach the riverbank by 4:30 PM to secure viewing spots."
        ),
        FestivalEvent(
            id = "urs_ajmer",
            name = "Annual Urs of Khwaja Gharib Nawaz",
            tradition = Tradition.ISLAM,
            monthRange = "January / February (Rajab Islamic Month)",
            specificDate = "January 28 - February 4, 2027",
            location = "Ajmer Sharif Dargah",
            state = "Rajasthan",
            description = "The world-renowned commemoration of Sufi Saint Khwaja Moinuddin Chishti's union with the Divine, drawing pilgrims of all faiths from across the world.",
            culturalSignificance = "Symbolizes spiritual oneness, unconditional charity, and devotion. Special Jannati Darwaza (Gates of Paradise) are opened only during this week.",
            rituals = listOf("Nightly Mehfil-e-Sama (Qawwali gatherings)", "Chadar offerings by heads of states and pilgrims", "Cooking and distribution in the historic mega cauldrons (Degs)", "Recitation of Fatiha and peace prayers"),
            tips = "Expect high crowds; book heritage accommodations well in advance and use designated shuttle routes."
        ),
        FestivalEvent(
            id = "gurpurab_amritsar",
            name = "Parkash Purab of Guru Nanak Dev Ji",
            tradition = Tradition.SIKHISM,
            monthRange = "November (Full Moon Day)",
            specificDate = "November 24, 2026",
            location = "Sri Harmandir Sahib, Amritsar",
            state = "Punjab",
            description = "The joyous celebration marking the birth anniversary of Guru Nanak Dev Ji, founder of Sikhism, who taught oneness of humanity and divine grace.",
            culturalSignificance = "The entire Golden Temple complex is illuminated with thousands of lamps and dazzling eco-friendly fireworks (Deepmala).",
            rituals = listOf("Prabhat Pheris (early morning devotional walks)", "Continuous 48-hour Akhand Path reading of Guru Granth Sahib", "Nagar Kirtan procession led by Panj Pyare", "Special celebratory Langar"),
            tips = "Attend the early morning Amrit Vela prayers between 3:30 AM and 5:00 AM for an unforgettable spiritual experience."
        ),
        FestivalEvent(
            id = "buddha_purnima",
            name = "Buddha Purnima (Vesak World Day)",
            tradition = Tradition.BUDDHISM,
            monthRange = "May (Vaisakha Purnima)",
            specificDate = "May 20, 2027",
            location = "Mahabodhi Temple, Bodh Gaya",
            state = "Bihar",
            description = "The thrice-blessed day commemorating the Birth, Supreme Enlightenment, and Mahaparinirvana of Gautama Buddha.",
            culturalSignificance = "International Buddhist sanghas from Sri Lanka, Tibet, Japan, Korea, Thailand, and Bhutan assemble in traditional robes for global peace chanting.",
            rituals = listOf("Watering of the sacred Bodhi Tree with scented waters", "World Peace March starting from 80-Foot Buddha Statue", "Recitation of the Suttas and Dhammacakkappavattana Sutta", "Distribution of kheer and fruit to the needy"),
            tips = "Wear white clothing; early morning meditation sessions under the Bodhi Tree start at 5:00 AM."
        ),
        FestivalEvent(
            id = "feast_velankanni",
            name = "Annual Feast of Our Lady of Good Health",
            tradition = Tradition.CHRISTIANITY,
            monthRange = "August 29 – September 8",
            specificDate = "September 8, 2026",
            location = "Velankanni Basilica",
            state = "Tamil Nadu",
            description = "A 10-day celebration commemorating the Nativity of the Blessed Virgin Mary and the historic apparitions at Velankanni.",
            culturalSignificance = "Attracts over 3 million pilgrims of multiple faiths. A grand 40-foot illuminated chariot carrying the statue of Mother Mary is drawn around the town.",
            rituals = listOf("Solemn Flag Hoisting ceremony on Aug 29", "Multi-lingual daily Holy Masses in 6 Indian languages", "Grand Evening Car Procession on the main coastal avenue", "Tonsuring and offering of flower garlands"),
            tips = "Special southern railway pilgrim express trains run during the festival period."
        ),
        FestivalEvent(
            id = "mahavir_jayanti",
            name = "Mahavir Janma Kalyanak",
            tradition = Tradition.JAINISM,
            monthRange = "March / April (Chaitra Sud 13)",
            specificDate = "April 8, 2027",
            location = "Dilwara, Palitana & Pawapuri",
            state = "Rajasthan / Gujarat / Bihar",
            description = "Celebrates the auspicious birth anniversary of Lord Mahavira, the 24th Tirthankara, champion of Ahimsa (universal non-violence) and truth.",
            culturalSignificance = "Temples are decorated with flags and fresh flowers. Devotees take pledges of vegetarianism, charity, and ethical living.",
            rituals = listOf("Early morning ceremonial bath (Abhisheka) of the Tirthankara idol", "Rath Yatra chariot processions through decorated town streets", "Lectures on the five vows: Ahimsa, Satya, Asteya, Brahmacharya, Aparigraha", "Feeding birds, animals, and charitable donations to shelter homes"),
            tips = "Visit local Jain Bhojanalayas for traditional festive sweet dishes like Moong Thal and Malpua."
        )
    )

    val faqs: List<Pair<String, String>> = listOf(
        "Is FaithJourney AI inclusive of all religions?" to "Yes! FaithJourney AI is built on the philosophy of universal respect, cultural neutrality, and inclusivity. We provide historical, architectural, and travel guidance for destinations of all religious traditions without bias.",
        "How does the AI Journey Planner generate itineraries?" to "Our AI evaluates your starting city, travel days, budget, mobility needs, dietary requirements, and family/senior preferences to create an optimized day-by-day timeline with travel routes, stay suggestions, and cultural etiquette.",
        "Can I modify the AI-generated itinerary?" to "Absolutely! You can tap buttons like 'Make Senior Friendly', 'Reduce Budget', 'Optimize Route', or enter any natural language modification request to customize your trip.",
        "Do you verify opening hours and entry rules?" to "We provide official guidelines and standard practices. However, because temple and festival schedules may vary during special rituals, we always provide direct guidance and tips for real-time validation.",
        "Does FaithJourney AI support offline access?" to "Yes! You can save your favorite destinations and generated itineraries to your device so they remain accessible even in remote pilgrimage areas with limited internet connectivity."
    )
}
