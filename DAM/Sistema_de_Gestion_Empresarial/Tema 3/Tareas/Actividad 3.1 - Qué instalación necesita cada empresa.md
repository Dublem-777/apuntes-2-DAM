---
asignatura: SGE
tema: 3
tipo: ejercicio
estado: completo
fecha: 2026-11-17
tags:
  - DAM/ejercicio
  - DAM/sge/instalacion-erp
  - DAM/sge/odoo
---

# Actividad 3.1 · ¿Qué instalación necesita cada empresa?

**Nombre y apellidos:** Daniel Madrid Mérida

## Caso A · Una pequeña papelería

### 1. Modalidad de instalación

**Instalación local monousuario**: Odoo (versión Community, que es gratuita) se instala en el único ordenador de la papelería, junto con su base de datos PostgreSQL, y el autónomo accede desde el navegador de ese mismo equipo (`http://localhost:8069`).

### 2. Justificación

- **Un solo equipo y un solo usuario.** No hace falta un servidor ni una red: el ordenador hace a la vez de servidor y de cliente. Montar una infraestructura cliente-servidor sería un gasto que no se aprovecharía.
- **Presupuesto reducido.** La edición Community no tiene coste de licencia y no hay cuota mensual como en la nube. Solo se paga, si acaso, la instalación inicial.
- **Trabajo sin depender de Internet.** Al estar todo en el propio equipo, puede vender y consultar existencias aunque se caiga la conexión. Con la nube, sin Internet no podría usar el ERP.
- **Sin personal informático.** El instalador de Odoo para Windows lo deja todo configurado (Odoo, Python y PostgreSQL) en unos pocos pasos, y nosotros como empresa instaladora le dejamos el sistema listo y le explicamos lo básico.

### 3. Requisitos técnicos

- **Hardware.** Comprobar que el ordenador tiene al menos 4 GB de RAM (mejor 8 GB), un procesador de varios núcleos y unos 10–20 GB libres en disco (mejor SSD). Odoo y PostgreSQL funcionan siempre en segundo plano y, si el equipo va justo, el resto de programas irán lentos.
- **Sistema operativo.** Ver que el sistema operativo es compatible y está actualizado (por ejemplo, Windows 10/11 de 64 bits) y que el usuario tiene permisos de administrador para la instalación, porque hay que instalar servicios.
- **Software.** Un navegador actualizado (Chrome, Firefox o Edge), que es la interfaz de Odoo, y comprobar que el puerto 8069 no lo usa otro programa ni lo bloquea el antivirus.
- **Copias de seguridad.** Un disco externo o un pendrive para las copias de la base de datos. Como todo está en un único equipo, si el disco falla se pierden todas las ventas y existencias.
- **Conectividad.** Para el uso diario no hace falta Internet, pero sí para la descarga inicial, las actualizaciones y la instalación de módulos nuevos.

### 4. Inconvenientes

- **Punto único de fallo.** Si el ordenador se avería, lo roban o se estropea el disco, la papelería se queda sin ERP y, si no tiene copias, pierde los datos.
- **El mantenimiento recae en el propio autónomo.** Las copias de seguridad y las actualizaciones las tiene que hacer él, y no tiene conocimientos técnicos. Si se olvida, el sistema queda desactualizado o sin respaldo.
- **No escala.** Si contrata a un empleado o quiere consultar las ventas desde casa o el móvil, la instalación local no lo permite sin configurar la red, y habría que migrar a otra modalidad.
- **Rendimiento compartido.** El ERP comparte recursos con el resto de programas del ordenador.

### 5. Módulos de Odoo

- **Punto de Venta (TPV).** Para cobrar en el mostrador de forma rápida (efectivo, tarjeta), imprimir tickets y registrar cada venta. Puede funcionar aunque no haya conexión.
- **Inventario.** Para controlar las existencias de cada producto: cada venta del TPV descuenta stock automáticamente y se pueden fijar existencias mínimas para saber cuándo pedir.
- **Compras.** Para hacer los pedidos a los proveedores de material de papelería y que, al recibirlos, se sumen al stock.
- **Facturación.** Para emitir facturas a los clientes que la pidan (colegios, empresas) y llevar un control básico de ingresos.

## Caso B · Una empresa de distribución

### 1. Modalidad de instalación

**Instalación cliente-servidor en infraestructura propia (on-premise)**: Odoo y PostgreSQL se instalan en el servidor de la empresa y los 25 trabajadores acceden desde sus equipos por la red local con el navegador, cada uno con su usuario.

### 2. Justificación

- **Varios usuarios a la vez con datos compartidos.** En el modelo cliente-servidor hay una sola base de datos central. Cuando ventas registra un pedido, almacén lo ve al momento y administración puede facturarlo, sin duplicar información.
- **Ya tiene servidor propio.** Se aprovecha una infraestructura que la empresa ya ha pagado, así que no hay que comprar hardware nuevo ni pagar cuotas de alojamiento.
- **Tiene departamento informático.** Hay personal capaz de administrar el servidor, hacer copias de seguridad, gestionar usuarios y aplicar actualizaciones, que es lo que exige esta modalidad.
- **Quiere los datos en sus instalaciones.** Con el servidor en la propia empresa, los datos de clientes, precios y ventas no salen de ella, y la empresa decide cómo se protegen y quién accede.

### 3. Requisitos técnicos

- **Hardware del servidor.** Dimensionarlo para unos 25 usuarios simultáneos: un procesador de 4 núcleos o más, al menos 8–16 GB de RAM, discos SSD (mejor en RAID para no perder datos si falla uno) y un SAI que lo proteja de los cortes de luz.
- **Sistema operativo y software.** Un sistema operativo de servidor compatible (lo habitual es Linux, por ejemplo Ubuntu Server LTS), PostgreSQL y la versión de Python que pide la versión de Odoo elegida. Conviene poner un proxy inverso (Nginx) delante de Odoo para usar HTTPS.
- **Red local.** Una red cableada fiable entre el servidor y los departamentos de administración, ventas y almacén. En el almacén suele hacer falta una buena cobertura Wi-Fi para tablets o lectores de códigos de barras.
- **Equipos cliente.** Los ordenadores de los empleados solo necesitan un navegador actualizado, pero hay que comprobar que llegan al servidor (puertos y cortafuegos).
- **Seguridad y copias.** Cortafuegos, usuarios con permisos por departamento y un sistema de copias de seguridad automáticas guardadas fuera del servidor (otro equipo o la nube).
- **Conectividad externa.** Solo si algún comercial necesita entrar desde fuera: habría que configurar una VPN o publicar el servidor de forma segura.

### 4. Inconvenientes

- **Inversión y mantenimiento propios.** La empresa paga el hardware, la electricidad y el tiempo del departamento informático. Las averías, las actualizaciones y la seguridad son responsabilidad suya.
- **Dependencia del servidor.** Si el servidor se cae, los 25 trabajadores se quedan sin ERP a la vez. Para evitarlo harían falta redundancia y copias, lo que encarece el sistema.
- **Acceso desde fuera más complicado.** Los comerciales que visitan clientes no pueden entrar fácilmente desde fuera de la oficina sin una VPN.
- **Escalabilidad limitada.** Si la empresa crece mucho, puede que haya que ampliar o cambiar el servidor.

### 5. Módulos de Odoo

- **Ventas.** Para que el departamento comercial haga presupuestos y pedidos de clientes. Al confirmar un pedido, se genera automáticamente la orden de entrega para el almacén.
- **Inventario.** Para que el almacén gestione las existencias, las ubicaciones, las recepciones y los envíos de mercancía, que es la actividad central de una distribuidora.
- **Compras.** Para pedir mercancía a los fabricantes y reponer stock, incluso con reglas de reabastecimiento automáticas.
- **Contabilidad / Facturación.** Para que administración facture los pedidos entregados, controle los cobros y pagos y lleve la contabilidad.
- **Empleados.** Para dar de alta a los trabajadores y organizarlos por departamentos, lo que sirve también para asignar los permisos de cada uno.

## Caso C · Una tienda de comercio electrónico

### 1. Modalidad de instalación

**Solución en la nube en modalidad SaaS**, en concreto **Odoo Online**: Odoo aloja y mantiene el ERP en sus servidores y la empresa paga una suscripción por usuario. Los empleados entran desde el navegador o la app móvil con su usuario, estén donde estén.

### 2. Justificación

- **Acceso desde cualquier lugar.** Al estar en Internet, cualquier empleado puede trabajar desde casa, desde otra ciudad o desde el móvil, sin VPN ni servidores propios.
- **No tienen administrador de servidores.** En SaaS el proveedor se encarga de la instalación, las actualizaciones, la seguridad y las copias de seguridad. La empresa solo usa el programa.
- **Crecimiento.** Añadir un trabajador nuevo es dar de alta un usuario más en la suscripción; no hay que comprar ni ampliar hardware. Si las ventas aumentan, el proveedor asume la carga.
- **Encaja con su negocio.** Una tienda online ya depende de Internet para vender, y Odoo incluye su propio módulo de tienda online, que queda conectado directamente con el inventario y la facturación.

### 3. Requisitos técnicos

- **Conectividad.** Es el requisito más importante: todos los empleados necesitan una conexión a Internet estable y con suficiente velocidad. Sin conexión no hay ERP. Conviene tener una conexión de respaldo (por ejemplo, datos móviles).
- **Dispositivos y navegador.** Los equipos solo necesitan un navegador actualizado o la app móvil de Odoo, así que valen ordenadores normales, portátiles o tablets. Hay que comprobar que son compatibles y están actualizados por seguridad.
- **Seguridad de las cuentas.** Contraseñas robustas y verificación en dos pasos, porque el ERP es accesible desde cualquier lugar de Internet y una cuenta robada daría acceso a los datos.
- **Plan y licencias.** Revisar qué plan de suscripción cubre los módulos que necesitan y cuánto costará cada usuario nuevo al crecer.
- **Dominio y pasarela de pago.** Para la tienda online, un dominio propio y una pasarela de pago (tarjeta, PayPal...) integrada con Odoo, además de comprobar dónde se guardan los datos (cumplimiento del RGPD).

### 4. Inconvenientes

- **Dependencia total de Internet y del proveedor.** Si se cae la conexión o el servicio de Odoo tiene una incidencia, no se puede trabajar ni gestionar pedidos.
- **Coste recurrente.** Se paga cada mes o cada año por usuario. A largo plazo, y con muchos trabajadores, puede salir más caro que una instalación propia.
- **Menos control y personalización.** En Odoo Online no se pueden instalar módulos de terceros ni programar libremente. Si en el futuro necesitan algo muy específico, tendrían que pasar a Odoo.sh o a una instalación propia.
- **Los datos están fuera de la empresa.** Están en servidores del proveedor; hay que confiar en su seguridad y revisar el contrato para saber qué pasa con los datos si se da de baja.

### 5. Módulos de Odoo

- **Comercio electrónico (eCommerce) y Sitio web.** Para montar la tienda online: catálogo de productos, carrito, pagos y pedidos que entran directamente en el ERP.
- **Ventas.** Para gestionar los pedidos que llegan de la web, su estado y los presupuestos a clientes que compren por volumen.
- **Inventario.** Para que el stock que se ve en la web sea el real y para preparar los envíos (integración con empresas de transporte).
- **Facturación.** Para emitir las facturas de cada pedido y controlar los cobros que llegan de la pasarela de pago.
- **CRM.** Para seguir a los clientes y sus oportunidades de venta y planificar campañas, útil para una empresa que está creciendo.


