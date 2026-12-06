-- Datos semilla del Tutor Virtual ESUCAR (H2 en memoria)

INSERT INTO hitos (id, titulo, objetivo, descripcion, formato_requerido) VALUES (1, '1. Planteamiento del problema', 'Definir el problema de investigacion, su contexto y justificacion.', 'Etapa inicial donde se delimita la situacion problematica en el ambito de la seguridad publica. Debes identificar el gap entre la situacion actual y la deseada, formular el problema en terminos interrogativos y establecer los objetivos general y especificos que guiaran todo el trabajo.', 'Documento de 4 a 6 paginas: antecedentes, descripcion del problema, formulacion del problema, objetivos, justificacion y delimitacion del estudio.');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (1, 'El problema esta claramente delimitado en ambito, espacio y tiempo');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (1, 'Los objetivos son coherentes con el problema planteado (general y especificos)');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (1, 'La justificacion explica el aporte practico y teorico del estudio');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (1, 'La redaccion es impersonal y en tiempo verbal adecuado');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (1, 'Formula el problema como una pregunta de investigacion central');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (1, 'Evita objetivos que no puedan medirse al final del estudio');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (1, 'Apoya los antecedentes con fuentes verificables y actualizadas');

INSERT INTO hitos (id, titulo, objetivo, descripcion, formato_requerido) VALUES (2, '2. Marco teorico', 'Sustentar la investigacion en teorias, conceptos y estudios previos.', 'Recoleccion y organizacion del conocimiento existente sobre las variables del estudio. Incluye definiciones conceptuales y operacionales, teorias que sustentan el estudio, investigaciones previas relacionadas y el modelo o sistema de variables.', 'Documento de 8 a 15 paginas con subcapitulos tematicos, citas segun norma APA 7 y referencias al final.');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (2, 'Las teorias citadas se relacionan explicitamente con las variables del estudio');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (2, 'Las citas APA 7 estan correctamente aplicadas (texto y lista de referencias)');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (2, 'Se distinguen antecedentes nacionales e internacionales');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (2, 'El sistema de variables esta explicito y coherente');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (2, 'Organiza el marco teorico por temas, no por autor');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (2, 'Cada parrafo de analisis debe integrar varias fuentes');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (2, 'Usa gestores bibliograficos para evitar errores de citacion');

INSERT INTO hitos (id, titulo, objetivo, descripcion, formato_requerido) VALUES (3, '3. Metodologia', 'Disenar el camino metodologico para responder la pregunta de investigacion.', 'Se define el enfoque de investigacion (cualitativo, cuantitativo o mixto), el tipo de estudio, la poblacion y muestra, las tecnicas e instrumentos de recoleccion y los criterios de validez y confiabilidad. Tambien se describen las consideraciones eticas del estudio.', 'Documento de 4 a 8 paginas: enfoque, tipo de investigacion, poblacion/muestra, tecnicas e instrumentos, validez/confiabilidad y aspectos eticos.');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (3, 'El enfoque es coherente con los objetivos y el tipo de estudio');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (3, 'La poblacion y la muestra estan descritas con criterios de seleccion claros');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (3, 'Los instrumentos estan validados o se describe su proceso de validacion');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (3, 'Se explicitan los aspectos eticos (consentimiento, anonimato, resguardo de datos)');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (3, 'Justifica por que el enfoque elegido responde a tus objetivos');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (3, 'Si disenaste el instrumento, describe su prueba piloto');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (3, 'No olvides la carta de presentacion institucional para la recoleccion');

INSERT INTO hitos (id, titulo, objetivo, descripcion, formato_requerido) VALUES (4, '4. Recogida de informacion', 'Ejecutar la aplicacion de los instrumentos y organizar los datos recolectados.', 'Implementacion del plan de recoleccion: aplicacion de encuestas, entrevistas o analisis documental, registro sistematico de la informacion y organizacion de los datos para su posterior analisis. Etapa critica de control de calidad de la informacion.', 'Registro de campo, planillas de recoleccion y memoria de la aplicacion de instrumentos (fechas, responsables y numero de casos obtenidos).');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (4, 'La aplicacion de instrumentos sigue el diseno metodologico declarado');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (4, 'La tasa de respuesta y los casos invalidos estan registrados');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (4, 'Los datos quedan organizados y respaldados para el analisis');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (4, 'Se documenta cualquier desviacion respecto del plan original');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (4, 'Lleva una bitacora con fecha y lugar de cada aplicacion');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (4, 'Verifica completitud de los instrumentos antes de cerrar la recoleccion');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (4, 'Respalda la informacion en dos lugares distintos');

INSERT INTO hitos (id, titulo, objetivo, descripcion, formato_requerido) VALUES (5, '5. Analisis de resultados', 'Procesar, analizar e interpretar la informacion recolectada.', 'Aplicacion de tecnicas de analisis (estadisticas descriptivas/inferenciales o analisis cualitativo de contenido), presentacion de resultados en tablas y figuras, e interpretacion a la luz del marco teorico y de los objetivos de la investigacion.', 'Documento de 6 a 12 paginas con tablas y figuras numeradas, analisis por objetivo especifico e interpretacion critica.');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (5, 'Cada objetivo especifico tiene su resultado asociado');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (5, 'Las tablas y figuras cumplen norma APA y son autoexplicativas');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (5, 'La interpretacion vincula resultados con el marco teorico');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (5, 'Se distingue con claridad entre resultado, analisis y discusion');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (5, 'Presenta primero el resultado y luego interpretalo');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (5, 'No introduzcas informacion nueva en la discusion');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (5, 'Usa software (SPSS, Excel, Atlas.ti) y documenta el proceso');

INSERT INTO hitos (id, titulo, objetivo, descripcion, formato_requerido) VALUES (6, '6. Conclusiones y recomendaciones', 'Responder la pregunta de investigacion y proponer lineamientos de accion.', 'Sintesis de los hallazgos principales, respuesta explicita a la pregunta de investigacion y a los objetivos, reflexion sobre limitaciones del estudio y recomendaciones practicas para la organizacion vinculada y para futuras investigaciones.', 'Documento de 2 a 4 paginas: conclusiones por objetivo, limitaciones, recomendaciones practicas y proyecciones de investigacion futura.');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (6, 'Las conclusiones responden directamente a la pregunta de investigacion');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (6, 'Se reconoce honestamente las limitaciones del estudio');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (6, 'Las recomendaciones son viables y estan dirigidas a actores identificados');
INSERT INTO hito_criterios (hito_id, criterio) VALUES (6, 'Se proponen lineamientos para investigaciones futuras');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (6, 'Una conclusion por objetivo especifico');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (6, 'Evita repetir literalmente los resultados');
INSERT INTO hito_consejos (hito_id, consejo) VALUES (6, 'Redacta recomendaciones accionables y priorizadas');

INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (1, '¿Cual es la diferencia entre objetivo general y objetivos especificos?', 'Metodologia', 'El objetivo general expresa el proposito global de la investigacion en una sola frase verificable. Los objetivos especificos desagregan ese proposito en acciones concretas y medibles que, en conjunto, permiten alcanzar el general. Cada objetivo especifico debe poder responderse con un resultado al final del estudio.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (2, '¿Como formulo correctamente el problema de investigacion?', 'Metodologia', 'Delimita primero el contexto (que, quien, donde y cuando), identifica la brecha entre la situacion actual y la deseada, y formula la pregunta central en terminos interrogativos. Debe ser investigable, especifica y no plantear una solucion de antemano.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (3, '¿Que enfoque de investigacion debo elegir para mi trabajo de titulo?', 'Metodologia', 'Depende de tus objetivos: el enfoque cuantitativo busca medir y generalizar (encuestas, analisis estadistico), el cualitativo busca comprender en profundidad (entrevistas, grupos focales) y el mixto integra ambos. Justifica siempre la eleccion respecto de los objetivos y del tipo de estudio.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (4, '¿Como valido un instrumento de recoleccion de datos?', 'Metodologia', 'Aplica una prueba piloto a una muestra pequena similar a la poblacion de estudio, somete el instrumento a juicio de expertos y calcula su confiabilidad (por ejemplo Alfa de Cronbach para escalas cuantitativas). Documenta ambos procesos en el capitulo de metodologia.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (5, '¿Como cito una fuente con dos autores en norma APA 7?', 'Citacion', 'En el texto se citan ambos apellidos unidos por ''y'' (en espanol) o ''&'' (entre parentesis). En la lista de referencias: Apellido, A. y Apellido, B. (Anio). Titulo de la obra. Editorial.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (6, '¿Que diferencia hay entre cita parentetica y narrativa?', 'Citacion', 'En la cita narrativa el autor forma parte de la oracion. En la cita parentetica la referencia va al final entre parentesis. Ambas requieren anio y, cuando se parafrasea una idea textual, pagina o parrafo.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (7, '¿Como referencio correctamente una pagina web o documento institucional?', 'Citacion', 'Incluye autor u organizacion, anio, titulo del documento, nombre del sitio y la URL. Si no hay fecha, se coloca (s.f.). Verifica siempre que la URL funcione al momento de la entrega.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (8, '¿Cual es el formato de entrega de los estados de avance?', 'Formato', 'Los avances se entregan en documento PDF con: portada institucional, indice, contenido desarrollado hasta la etapa correspondiente y lista de referencias. Debe respetarse el margen, la fuente y la numeracion de paginas definidos por la Escuela. Revisa siempre la pauta vigente del semestre.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (9, '¿Cuantas paginas debe tener el trabajo de titulo final?', 'Formato', 'Depende del reglamento vigente de la Escuela y del tipo de estudio; como referencia, los trabajos de titulacion suelen tener entre 40 y 80 paginas sin anexos. Confirma el rango en la pauta de evaluacion de tu semestre antes de planificar la redaccion.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (10, '¿Como organizo las referencias si uso fuentes digitales?', 'Formato', 'Todas las fuentes citadas en el texto deben aparecer en la lista de referencias y viceversa, ordenadas alfabeticamente por apellido del primer autor, con sangria francesa y formato APA 7. Un gestor bibliografico (Mendeley, Zotero) reduce errores y actualiza el formato automaticamente.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (11, '¿Que hago si mi profesor guia me pide cambios fuera de la pauta?', 'Formato', 'Registra los cambios solicitados en tu bitacora de avance y confirma por escrito (correo) el alcance de los ajustes. La pauta publicada sigue siendo la base de evaluacion; los ajustes del profesor guia se documentan como observaciones del proceso.');
INSERT INTO faq (id, pregunta, categoria, respuesta) VALUES (12, '¿Como defino la poblacion y la muestra de mi estudio?', 'Metodologia', 'La poblacion es el conjunto completo de sujetos o casos que responden a tus criterios de seleccion; la muestra es el subconjunto efectivamente estudiado. Describe criterios de inclusion y exclusion, tamano y tecnica de muestreo (probabilistico o no probabilistico), justificando la decision.');

-- Entregables de ejemplo (enviados por otros estudiantes)
INSERT INTO entregables (titulo, etapa, descripcion, fecha_limite, estado, creado_en) VALUES ('Avance 1 - Planteamiento del problema', '1. Planteamiento del problema', 'Debe incluir: Portada institucional, Indice, Contenido del capitulo', 1794500000000, 'ENVIADO', '2026-11-02 10:15:00');
INSERT INTO entregables (titulo, etapa, descripcion, fecha_limite, estado, creado_en) VALUES ('Avance 2 - Marco teorico', '2. Marco teorico', 'Debe incluir: Contenido del capitulo, Referencias APA 7', 1795200000000, 'EN_DESARROLLO', '2026-11-05 16:40:00');
