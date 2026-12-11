package com.example.data.datasource

import com.example.data.model.HidalgoCategory
import com.example.data.model.HidalgoIconKey
import com.example.data.model.HidalgoItem
import com.example.data.model.TriviaQuestion

/**
 * Fuente de datos curada con gastronomía típica, los 9 Pueblos Mágicos,
 * atractivos naturales/culturales y preguntas de trivia del estado de Hidalgo.
 */
object HidalgoDataSource {

    val catalogItems: List<HidalgoItem> = listOf(
        // Gastronomía (10)
        HidalgoItem(
            id = "paste_rdm",
            name = "Paste Tradicional",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Real del Monte / Pachuca",
            shortDescription = "Empanada horneada de masa crujiente con relleno crudo que se cuece en su propio jugo.",
            detailInfo = "Herencia de los mineros de Cornualles llegados en el siglo XIX. El paste minero original lleva papa, carne molida o picada, poro, cebolla y chile; la trenza servía para sujetarlo sin ensuciar el relleno con polvo de mina.",
            estimatedPrice = 32.0,
            priceNote = "Pieza individual",
            iconKey = HidalgoIconKey.PASTE,
            travelTip = "Pruébalo recién salido del horno; además del tradicional de papa con carne, hay de frijol, mole y manzana."
        ),
        HidalgoItem(
            id = "barbacoa_actopan",
            name = "Barbacoa de Borrego",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Actopan / Valle del Mezquital",
            shortDescription = "Carne de borrego cocida lentamente en horno de tierra envuelta en pencas de maguey.",
            detailInfo = "Se prepara en hoyo de piedra volcánica calentado con leña de encino o mezquite. Debajo de la carne se coloca un cazo con garbanzos, arroz, chile guajillo y especias para obtener el tradicional consomé.",
            estimatedPrice = 180.0,
            priceNote = "Orden de 250 g con consomé",
            iconKey = HidalgoIconKey.BARBACOA,
            travelTip = "Llega temprano en fin de semana (antes de las 11:00 a. m.) a mercados de Actopan o Tulancingo para alcanzar espaldilla y pancita."
        ),
        HidalgoItem(
            id = "zacahuil_huasteca",
            name = "Zacahuil Huasteco",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Huejutla / Huasteca Hidalguense",
            shortDescription = "Tamal ceremonial gigante de masa martajada con chiles secos y carne de cerdo o guajolote.",
            detailInfo = "Envuelto en hojas de plátano o papatla y cocido en horno de barro durante horas. Puede medir hasta metro y medio y se sirve tradicionalmente en fiestas comunitarias y domingos de plaza.",
            estimatedPrice = 75.0,
            priceNote = "Porción generosa en hoja",
            iconKey = HidalgoIconKey.ZACAHUIL,
            travelTip = "Acompáñalo con chiles en vinagre, cebolla morada encurtida y café de olla de la región."
        ),
        HidalgoItem(
            id = "ximbo_actopan",
            name = "Ximbó",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Actopan / San Salvador",
            shortDescription = "Pollo o chamorro de cerdo adobado con chile guajillo y nopales cocido al vapor en penca.",
            detailInfo = "Su nombre en otomí (hñähñu) significa 'corazón de maguey'. La carne marinada con nopales, cueritos y cebolla se sella en pencas tiernas de maguey dentro del mismo horno subterráneo de la barbacoa.",
            estimatedPrice = 150.0,
            priceNote = "Orden individual con tortillas",
            iconKey = HidalgoIconKey.XIMBO,
            travelTip = "Ideal para pedir al centro en penca completa si viajas en grupo."
        ),
        HidalgoItem(
            id = "escamoles_mezquital",
            name = "Escamoles al Epazote",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Valle del Mezquital / Pachuca",
            shortDescription = "Larvas de hormiga güijera salteadas en mantequilla con epazote y chile verde.",
            detailInfo = "Conocidos como el 'caviar mexicano', se recolectan artesanalmente entre marzo y mayo en nidos subterráneos bajo nopales y magueyes. De textura suave y sabor ligeramente nuecero.",
            estimatedPrice = 340.0,
            priceNote = "Platillo de temporada",
            iconKey = HidalgoIconKey.ESCAMOLES,
            travelTip = "Su temporada fresca es de marzo a mayo; búscalos en fondas tradicionales del Valle del Mezquital."
        ),
        HidalgoItem(
            id = "mixiotes_carnero",
            name = "Mixiotes de Carnero",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Ixmiquilpan / Valle del Mezquital",
            shortDescription = "Carne enchilada cocida al vapor dentro de la cutícula fina de la hoja de maguey.",
            detailInfo = "La membrana llamada mixiote conserva el aroma de las hojas de aguacate, laurel, comino y chiles secos. Es un platillo festivo emblemático de las comunidades magueyeras de Hidalgo.",
            estimatedPrice = 135.0,
            priceNote = "Pieza con arroz y tortillas",
            iconKey = HidalgoIconKey.PLATILLO,
            travelTip = "También encontrarás variantes de pollo, conejo o nopal con champiñones en mercados locales."
        ),
        HidalgoItem(
            id = "guajolote_tulancingo",
            name = "Guajolote de Tulancingo",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Tulancingo",
            shortDescription = "Antojito nocturno emblemático: telera rellena de enchiladas, frijoles, huevo o carne.",
            detailInfo = "Pese al nombre, no lleva pavo: es una torta tradicional frita en manteca o aceite rellena con enchiladas rojas o verdes, frijoles refritos, queso, cebolla y guisado al gusto.",
            estimatedPrice = 55.0,
            priceNote = "Pieza sencilla o combinada",
            iconKey = HidalgoIconKey.PASTE,
            travelTip = "Se disfruta mejor por la tarde-noche en los puestos del centro de Tulancingo."
        ),
        HidalgoItem(
            id = "chinicuiles_salsa",
            name = "Chinicuiles Tostados",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Mezquital / Altiplano",
            shortDescription = "Gusanos rojos de maguey tostados al comal y servidos con guacamole o salsa de molcajete.",
            detailInfo = "Recolectados en época de lluvias en la raíz del maguey, aportan un sabor ahumado muy apreciado. También se utilizan para preparar la tradicional sal de gusano.",
            estimatedPrice = 260.0,
            priceNote = "Orden de temporada",
            iconKey = HidalgoIconKey.ESCAMOLES,
            travelTip = "Su mejor temporada es entre agosto y octubre tras las lluvias de verano."
        ),
        HidalgoItem(
            id = "tlacoyos_alverjon",
            name = "Tlacoyos de Alverjón y Haba",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Zempoala / Tianguis del estado",
            shortDescription = "Antojitos de masa azul o blanca cocidos al comal con nopales, queso y salsa verde.",
            detailInfo = "De forma romboidal y herencia prehispánica, en Hidalgo destacan los rellenos de alverjón (chícharo seco), haba, requesón y frijol negro molido con hoja de aguacate.",
            estimatedPrice = 45.0,
            priceNote = "Orden de 2 piezas preparadas",
            iconKey = HidalgoIconKey.PLATILLO,
            travelTip = "Prueba los de maíz azul en los tianguis dominicales acompañados de salsa de xoconostle."
        ),
        HidalgoItem(
            id = "pulque_curados",
            name = "Pulque Natural y Curados",
            category = HidalgoCategory.GASTRONOMIA,
            region = "Apan / Zempoala / Singuilucan",
            shortDescription = "Bebida fermentada de aguamiel de maguey, natural o combinada con frutas y semillas.",
            detailInfo = "Los Llanos de Apan fueron el corazón de las grandes haciendas pulqueras de México. Los curados combinan el pulque con sabores como piñón, avena, guayaba, apio, nuez o xoconostle.",
            estimatedPrice = 50.0,
            priceNote = "Jarro o litro artesanal",
            iconKey = HidalgoIconKey.BEBIDA,
            travelTip = "Visita una hacienda pulquera o tinacal tradicional en Apan o Zempoala para conocer la extracción del aguamiel."
        ),

        // Los 9 Pueblos Mágicos de Hidalgo
        HidalgoItem(
            id = "real_del_monte",
            name = "Real del Monte",
            category = HidalgoCategory.PUEBLOS_MAGICOS,
            region = "Comarca Minera (2,700 m s. n. m.)",
            shortDescription = "Pueblo minero entre neblina con tejados rojos, callejones empedrados y cuna del paste.",
            detailInfo = "Destacan la Mina de Acosta, el Panteón Inglés de 1851, la Capilla de la Santa Veracruz y el Museo del Paste. Su clima frío de montaña invita a recorrer portales con café de olla y pastes recién horneados.",
            estimatedPrice = 120.0,
            priceNote = "Acceso a museos y minas",
            iconKey = HidalgoIconKey.PUEBLO_MINERO,
            travelTip = "Lleva chamarra abrigadora incluso en verano: por la tarde suele bajar la neblina."
        ),
        HidalgoItem(
            id = "huasca_ocampo",
            name = "Huasca de Ocampo",
            category = HidalgoCategory.PUEBLOS_MAGICOS,
            region = "Corredor de la Montaña",
            shortDescription = "El primer Pueblo Mágico de México, famoso por sus ex haciendas, bosques y duendes.",
            detailInfo = "Nombrado en 2001 como el primer Pueblo Mágico del país. Alberga la Ex Hacienda de Santa María Regla, San Miguel Regla, el Bosque de las Truchas y el Museo de los Duendes.",
            estimatedPrice = 150.0,
            priceNote = "Recorridos en haciendas y parques",
            iconKey = HidalgoIconKey.BOSQUE,
            travelTip = "Combina la visita al centro con los Prismas Basálticos, que están a solo 10 minutos."
        ),
        HidalgoItem(
            id = "mineral_del_chico",
            name = "Mineral del Chico",
            category = HidalgoCategory.PUEBLOS_MAGICOS,
            region = "Sierra de Pachuca",
            shortDescription = "Villa enclavada entre peñas rocosas, bosques de oyamel y rutas de ecoturismo.",
            detailInfo = "Rodeado por el Parque Nacional El Chico (decretado en 1898), es ideal para senderismo, escalada en Peña del Cuervo, tirolesa y gastronomía de trucha arcoíris.",
            estimatedPrice = 90.0,
            priceNote = "Acceso parque / actividades",
            iconKey = HidalgoIconKey.BOSQUE,
            travelTip = "Sube temprano al mirador Peña del Cuervo antes de que se cubra el valle con nubes."
        ),
        HidalgoItem(
            id = "tecozautla",
            name = "Tecozautla",
            category = HidalgoCategory.PUEBLOS_MAGICOS,
            region = "Valle de Tecozautla",
            shortDescription = "Pueblo de arquitectura colonial, manantiales termales y el imponente reloj El Torreón.",
            detailInfo = "Cuenta con balnearios de aguas termales naturales, el géiser natural más impresionante del centro de México, la zona arqueológica El Pañhú y dulces típicos de nuez y guayaba.",
            estimatedPrice = 160.0,
            priceNote = "Entrada balneario / géiser",
            iconKey = HidalgoIconKey.GEISER,
            travelTip = "Tiene clima más cálido que la montaña; lleva traje de baño y bloqueador."
        ),
        HidalgoItem(
            id = "huichapan",
            name = "Huichapan",
            category = HidalgoCategory.PUEBLOS_MAGICOS,
            region = "Occidente Hidalguense",
            shortDescription = "Pueblo de cantera rosa donde se conmemoró por primera vez el Grito de Independencia en 1812.",
            detailInfo = "Su centro histórico luce portales coloniales, la Capilla de Guadalupe, el Museo de Arqueología e Historia, pinturas rupestres en Boyé y el impresionante Acueducto El Saucillo.",
            estimatedPrice = 80.0,
            priceNote = "Museos y recorridos guiados",
            iconKey = HidalgoIconKey.MONUMENTO,
            travelTip = "Prueba el carnavalito (bebida tradicional de jugo de naranja con aguardiente y canela) y la cecina huichapense."
        ),
        HidalgoItem(
            id = "zimapan",
            name = "Zimapán",
            category = HidalgoCategory.PUEBLOS_MAGICOS,
            region = "Sierra Gorda Hidalguense",
            shortDescription = "Entrada a la Sierra Gorda entre cañones profundos, presa hidroeléctrica y grutas.",
            detailInfo = "Destacan la Parroquia de San Juan Bautista del siglo XVIII, el cañón del Infiernillo en la presa Fernando Hiriart, el Parque Nacional Los Mármoles y grutas de Xajhá.",
            estimatedPrice = 140.0,
            priceNote = "Recorrido en lancha / parque",
            iconKey = HidalgoIconKey.MIRADOR,
            travelTip = "Organiza al menos un día completo si planeas bajar a las aguas termales de las grutas de Xajhá."
        ),
        HidalgoItem(
            id = "zempoala",
            name = "Zempoala",
            category = HidalgoCategory.PUEBLOS_MAGICOS,
            region = "Altiplano Hidalguense",
            shortDescription = "Tierra de haciendas pulqueras, arquitectura conventual del siglo XVI y vía del Padre Tembleque.",
            detailInfo = "Hogar del Ex Convento de Todos los Santos, su famosa picota colonial y haciendas históricas dedicadas al maguey. Es puerta directa hacia los arcos del Acueducto del Padre Tembleque.",
            estimatedPrice = 70.0,
            priceNote = "Recorrido histórico y haciendas",
            iconKey = HidalgoIconKey.ACUEDUCTO,
            travelTip = "Visita sus haciendas en fin de semana para degustar cocina tradicional de comal."
        ),
        HidalgoItem(
            id = "metztitlan",
            name = "Metztitlán",
            category = HidalgoCategory.PUEBLOS_MAGICOS,
            region = "Barranca de Metztitlán",
            shortDescription = "Oasis semidesértico rodeado de cactáceas gigantes, laguna y un convento agustino monumental.",
            detailInfo = "Ubicado dentro de la Reserva de la Biosfera Barranca de Metztitlán. Destaca el Convento de los Santos Reyes del siglo XVI, la laguna de Metztitlán y senderos entre biznagas milenarias.",
            estimatedPrice = 60.0,
            priceNote = "Acceso reserva / ex convento",
            iconKey = HidalgoIconKey.MIRADOR,
            travelTip = "Lleva agua, gorra y calzado cómodo para caminar por los miradores de la barranca."
        ),
        HidalgoItem(
            id = "acaxochitlan",
            name = "Acaxochitlán",
            category = HidalgoCategory.PUEBLOS_MAGICOS,
            region = "Sierra Otomí-Tepehua",
            shortDescription = "Pueblo de neblina, bordados indígenas, presas rodeadas de pinos y tradición panadera.",
            detailInfo = "Famoso por sus hongos silvestres en temporada, el pan artesanal de queso y piloncillo, la Presa El Tejocotal, cascadas de Chimalapa y su herencia textil otomí y nahua.",
            estimatedPrice = 85.0,
            priceNote = "Paseo en presa y cascadas",
            iconKey = HidalgoIconKey.BOSQUE,
            travelTip = "Ideal entre julio y septiembre si te interesa probar platillos con hongos silvestres de la sierra."
        ),

        // Atractivos Naturales y Culturales (8)
        HidalgoItem(
            id = "prismas_basalticos",
            name = "Prismas Basálticos",
            category = HidalgoCategory.ATRACTIVOS,
            region = "Santa María Regla, Huasca",
            shortDescription = "Columnas geométricas de basalto de hasta 40 metros bañadas por cascadas de agua clara.",
            detailInfo = "Formadas hace millones de años por el enfriamiento lento de lava volcánica, estas columnas hexagonales y pentagonales fueron dibujadas por Alexander von Humboldt en 1803. Incluye puentes colgantes y miradores.",
            estimatedPrice = 100.0,
            priceNote = "Entrada general al parque",
            iconKey = HidalgoIconKey.PRISMAS,
            travelTip = "Llega antes de las 10:30 a. m. para cruzar el puente colgante con poca gente y mejor luz para fotos."
        ),
        HidalgoItem(
            id = "grutas_tolantongo",
            name = "Grutas de Tolantongo",
            category = HidalgoCategory.ATRACTIVOS,
            region = "Cardonal, Valle del Mezquital",
            shortDescription = "Cañón de aguas termales turquesa con pozas en la montaña, gruta vaporosa y río cálido.",
            detailInfo = "Sus aguas minerales mantienen una temperatura promedio entre 35 °C y 38 °C gracias al calor geotérmico de la sierra. Destacan la Gruta principal, el Túnel de vapor, el Paraíso Escondido y las pozas panorámicas.",
            estimatedPrice = 230.0,
            priceNote = "Entrada general por día",
            iconKey = HidalgoIconKey.GRUTAS,
            travelTip = "Lleva efectivo para entradas y estacionamiento, además de zapatos acuáticos antideslizantes."
        ),
        HidalgoItem(
            id = "zona_tula",
            name = "Zona Arqueológica de Tula",
            category = HidalgoCategory.ATRACTIVOS,
            region = "Tula de Allende",
            shortDescription = "Antigua capital tolteca famosa por los imponentes Atlantes de basalto de 4.6 metros.",
            detailInfo = "Tollan-Xicocotitlan alcanzó su apogeo entre los años 900 y 1150 d. C. Puedes recorrer el Templo de Tlahuizcalpantecuhtli, el Palacio Quemado, juegos de pelota y el museo Jorge R. Acosta.",
            estimatedPrice = 95.0,
            priceNote = "Boleto INAH general",
            iconKey = HidalgoIconKey.ARQUEOLOGIA,
            travelTip = "Recorre el sitio por la mañana porque hay poca sombra en la explanada ceremonial."
        ),
        HidalgoItem(
            id = "reloj_pachuca",
            name = "Reloj Monumental de Pachuca",
            category = HidalgoCategory.ATRACTIVOS,
            region = "Centro Histórico de Pachuca",
            shortDescription = "Torre neoclásica de cantera blanca de 40 metros inaugurada en 1910 en la Plaza Independencia.",
            detailInfo = "Su maquinaria inglesa suena con los mismos acordes que el Big Ben de Londres. La torre de cuatro cuerpos representa Libertad, Independencia, Constitución y Reforma.",
            estimatedPrice = 50.0,
            priceNote = "Plaza gratuita / mirador local",
            iconKey = HidalgoIconKey.MONUMENTO,
            travelTip = "Escucha las campanadas a las 12:00 p. m. o 6:00 p. m. y camina hacia el Museo de Fotografía cercano."
        ),
        HidalgoItem(
            id = "pena_del_aire",
            name = "Peña del Aire",
            category = HidalgoCategory.ATRACTIVOS,
            region = "Huasca de Ocampo",
            shortDescription = "Mirador natural frente a un profundo cañón con una enorme roca suspendida sobre el abismo.",
            detailInfo = "Parte del Geoparque Comarca Minera de la UNESCO. Ofrece senderos ecológicos, tirolesa panorámica, columpio extremo y cielos nocturnos certificados para astroturismo.",
            estimatedPrice = 70.0,
            priceNote = "Acceso comunitario al parque",
            iconKey = HidalgoIconKey.MIRADOR,
            travelTip = "Usa tenis con buen agarre; el camino de acceso es de terracería transitable."
        ),
        HidalgoItem(
            id = "acueducto_tembleque",
            name = "Acueducto del Padre Tembleque",
            category = HidalgoCategory.ATRACTIVOS,
            region = "Zempoala / Nopaltepec",
            shortDescription = "Obra hidráulica novohispana del siglo XVI declarada Patrimonio Mundial por la UNESCO.",
            detailInfo = "Construido entre 1545 y 1562 bajo dirección de fray Francisco de Tembleque y manos indígenas, alcanza 48 km de longitud con su espectacular arquería mayor de 68 arcos sobre el río Papalote.",
            estimatedPrice = 40.0,
            priceNote = "Acceso libre / visita guiada local",
            iconKey = HidalgoIconKey.ACUEDUCTO,
            travelTip = "El tramo de la arquería monumental en Santiago Tepeyahualco es ideal para fotografía al atardecer."
        ),
        HidalgoItem(
            id = "parque_los_marmoles",
            name = "Parque Nacional Los Mármoles",
            category = HidalgoCategory.ATRACTIVOS,
            region = "Zimapán / Jacala / Pacula",
            shortDescription = "Bosques de pino y encino coronando la imponente Barranca de San Vicente y el Cerro Cangandhó.",
            detailInfo = "Decretado en 1936, protege más de 23,000 hectáreas en la Sierra Gorda. Destaca la Piedra Imán, el mirador de la Encarnación y ruinas de antiguas fundidoras de hierro del siglo XIX.",
            estimatedPrice = 60.0,
            priceNote = "Acceso ecoturístico",
            iconKey = HidalgoIconKey.BOSQUE,
            travelTip = "Lleva ropa térmica si acampas o visitas el pueblo minero de La Encarnación."
        ),
        HidalgoItem(
            id = "bosque_truchas_zembo",
            name = "El Zembo y Bosque de las Truchas",
            category = HidalgoCategory.ATRACTIVOS,
            region = "Huasca de Ocampo",
            shortDescription = "Lagunas cristalinas rodeadas de pinos donde puedes pescar tu propia trucha y pasear en lancha.",
            detailInfo = "Entorno familiar perfecto dentro del Corredor de la Montaña, con criaderos de trucha arcoíris fresca preparada al momento, lanchas de remo, cuatrimotos y áreas de picnic.",
            estimatedPrice = 80.0,
            priceNote = "Acceso / renta de lancha",
            iconKey = HidalgoIconKey.BOSQUE,
            travelTip = "Pide la trucha empapelada con epazote o al ajillo junto al lago."
        )
    )

    val triviaQuestions: List<TriviaQuestion> = listOf(
        TriviaQuestion(
            id = 1,
            question = "¿Cuál fue el primer Pueblo Mágico nombrado en todo México en 2001?",
            options = listOf("Real del Monte", "Huasca de Ocampo", "Mineral del Chico", "Zempoala"),
            correctAnswerIndex = 1,
            explanation = "Huasca de Ocampo recibió el primer nombramiento oficial de Pueblo Mágico de México en octubre de 2001."
        ),
        TriviaQuestion(
            id = 2,
            question = "¿De qué región europea llegaron los mineros que trajeron la receta original del paste a Real del Monte?",
            options = listOf("Escocia", "Cornualles, Inglaterra", "Asturias, España", "Baviera, Alemania"),
            correctAnswerIndex = 1,
            explanation = "Los mineros córnicos (de Cornualles, Reino Unido) llegaron en 1824 e introdujeron el 'cornish pasty', adaptado como paste."
        ),
        TriviaQuestion(
            id = 3,
            question = "¿Qué significa la palabra otomí 'Ximbó'?",
            options = listOf("Tierra caliente", "Corazón de maguey", "Fuego sagrado", "Montaña de plata"),
            correctAnswerIndex = 1,
            explanation = "Ximbó proviene del hñähñu (otomí) y alude al corazón o penca tierna del maguey en la que se cuece al vapor."
        ),
        TriviaQuestion(
            id = 4,
            question = "¿Qué famoso naturalista alemán dibujó y dio a conocer al mundo los Prismas Basálticos en 1803?",
            options = listOf("Charles Darwin", "Alexander von Humboldt", "Carl Linnaeus", "Gregor Mendel"),
            correctAnswerIndex = 1,
            explanation = "Alexander von Humboldt visitó la barranca de Santa María Regla en 1803 y publicó sus grabados en Europa."
        ),
        TriviaQuestion(
            id = 5,
            question = "¿En qué municipio hidalguense se encuentran las Grutas de Tolantongo?",
            options = listOf("Ixmiquilpan", "Cardonal", "Actopan", "Tula de Allende"),
            correctAnswerIndex = 1,
            explanation = "Las Grutas de Tolantongo están ubicadas en el municipio de Cardonal, dentro del Valle del Mezquital."
        ),
        TriviaQuestion(
            id = 6,
            question = "¿Qué ingrediente envuelve tradicionalmente al Zacahuil de la Huasteca Hidalguense?",
            options = listOf("Hojas de aguacate", "Hojas de plátano o papatla", "Pencas de nopal", "Totomoxtle blanco"),
            correctAnswerIndex = 1,
            explanation = "El zacahuil se envuelve en varias capas de hojas de plátano o papatla antes de cocerse en horno de leña."
        ),
        TriviaQuestion(
            id = 7,
            question = "¿Cuál es el árbol símbolo del Parque Nacional El Chico en Mineral del Chico?",
            options = listOf("Cactus órgano", "Oyamel y pino", "Palma real", "Ahuejote"),
            correctAnswerIndex = 1,
            explanation = "El Parque Nacional El Chico protege densos bosques templados de oyamel, pino y encino en la Sierra de Pachuca."
        ),
        TriviaQuestion(
            id = 8,
            question = "¿Con qué otro nombre gastronómico se conoce popularmente a los escamoles?",
            options = listOf("Oro negro del maguey", "Caviar mexicano", "Perlas de la sierra", "Trufa del altiplano"),
            correctAnswerIndex = 1,
            explanation = "Por su delicada textura y recolección estacional, los escamoles son reconocidos mundialmente como el 'caviar mexicano'."
        ),
        TriviaQuestion(
            id = 9,
            question = "¿Cuántos Pueblos Mágicos tiene oficialmente el estado de Hidalgo?",
            options = listOf("5", "7", "9", "12"),
            correctAnswerIndex = 2,
            explanation = "Hidalgo cuenta con 9 Pueblos Mágicos: Huasca, Real del Monte, Mineral del Chico, Huichapan, Tecozautla, Zimapán, Zempoala, Metztitlán y Acaxochitlán."
        ),
        TriviaQuestion(
            id = 10,
            question = "¿Qué cultura mesoamericana esculpió los famosos Atlantes de la Zona Arqueológica de Tula?",
            options = listOf("Maya", "Tolteca", "Zapoteca", "Olmeca"),
            correctAnswerIndex = 1,
            explanation = "Los Atlantes de Tula, guerreros de 4.6 metros de altura, pertenecen a la cultura tolteca en Tollan-Xicocotitlan."
        ),
        TriviaQuestion(
            id = 11,
            question = "¿En qué año se inauguró el Reloj Monumental de Pachuca?",
            options = listOf("1857", "1910", "1938", "1950"),
            correctAnswerIndex = 1,
            explanation = "El Reloj Monumental de Pachuca fue inaugurado el 15 de septiembre de 1910 para conmemorar el Centenario de la Independencia."
        ),
        TriviaQuestion(
            id = 12,
            question = "¿Qué obra hidráulica entre Zempoala y Nopaltepec es Patrimonio de la Humanidad por la UNESCO?",
            options = listOf("Presa Endhó", "Acueducto del Padre Tembleque", "Canal de Actopan", "Acueducto de Real del Monte"),
            correctAnswerIndex = 1,
            explanation = "El Acueducto del Padre Tembleque, construido en el siglo XVI, fue inscrito como Patrimonio Mundial por la UNESCO en 2015."
        ),
        TriviaQuestion(
            id = 13,
            question = "¿En qué Pueblo Mágico hidalguense se celebró por primera vez el Grito de Independencia el 16 de septiembre de 1812?",
            options = listOf("Huichapan", "Tecozautla", "Zimapán", "Metztitlán"),
            correctAnswerIndex = 0,
            explanation = "Ignacio López Rayón y Andrés Quintana Roo conmemoraron por primera vez el Grito de Independencia en El Chapitel de Huichapan en 1812."
        ),
        TriviaQuestion(
            id = 14,
            question = "¿Qué bebida tradicional se elabora fermentando el aguamiel extraído del maguey?",
            options = listOf("Tuba", "Pulque", "Tejuino", "Posol"),
            correctAnswerIndex = 1,
            explanation = "El pulque es la bebida fermentada tradicional del aguamiel de maguey, histórica en los Llanos de Apan y Zempoala."
        ),
        TriviaQuestion(
            id = 15,
            question = "¿Qué es en realidad el platillo nocturno conocido como 'Guajolote' en Tulancingo?",
            options = listOf("Caldo de pavo ahumado", "Una telera frita rellena de enchiladas y guisado", "Un tamal dulce de maíz", "Mole verde con guajolote"),
            correctAnswerIndex = 1,
            explanation = "En Tulancingo, el guajolote es una torta tradicional frita rellena con enchiladas, frijoles y distintos guisados."
        ),
        TriviaQuestion(
            id = 16,
            question = "¿Qué reserva natural de Hidalgo protege un ecosistema semidesértico con biznagas y un convento del siglo XVI?",
            options = listOf("Los Mármoles", "Barranca de Metztitlán", "El Chico", "La Malinche"),
            correctAnswerIndex = 1,
            explanation = "La Reserva de la Biosfera Barranca de Metztitlán combina vegetación cactácea, la laguna y el Convento de los Santos Reyes."
        ),
        TriviaQuestion(
            id = 17,
            question = "¿Cuál es el atractivo geotérmico más famoso de Tecozautla?",
            options = listOf("Volcán de lodo", "Géiser natural", "Glaciar de sierra", "Cenote azul"),
            correctAnswerIndex = 1,
            explanation = "Tecozautla alberga un impresionante géiser natural de vapor y aguas termales a más de 90 °C en su nacimiento."
        ),
        TriviaQuestion(
            id = 18,
            question = "¿Qué parque y mirador de Huasca forma parte del Geoparque Comarca Minera con una enorme roca sobre el cañón?",
            options = listOf("Peña del Aire", "Cerro del Cubilete", "Peña de Bernal", "Pico de Orizaba"),
            correctAnswerIndex = 0,
            explanation = "Peña del Aire es uno de los geositios más espectaculares del Geoparque Comarca Minera en Huasca de Ocampo."
        )
    )
}
