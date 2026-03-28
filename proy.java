import java.io.*;
public class proy
{
public static class pelicula
{
String Titulopelicula,Detallepelicula,Generopelicula;
String Nombre,Apellido;
}
public static class musica
{
String Titulomusica,Detallemusica,Generomusica;
String Nombre,Apellido;
}
public static class pdf
{
String Titulopdf,Detallepdf,Generopdf;
String Nombre,Apellido;
}
public static class foto
{
String Titulofoto,Detallefoto,Generofoto;
String Nombre,Apellido;
}
public static class programa
{
String Tituloprograma,Detalleprograma,Generoprograma;
String Nombre,Apellido;
}
public static void main(String[] args)throws IOException
{
pelicula [] pel=new pelicula[200];
musica [] mus=new musica[200];
pdf [] pd=new pdf[200];
foto [] fot=new foto[200];
programa [] pro=new programa[200];
int narchivosaingresar=0, opcion,tipo;
int contpel=0, contmus=0, contpdf=0, contfot=0, contpro=0;
String titulopelicula, detallespelicula, generopelicula;
do{
System.out.println(" LIBRERIA DE ARCHIVOS");
System.out.println("*****************************************************************************");
System.out.println("Lista de actos a ejecutar :");
System.out.println(" 1. Registrar Datos o Informacion\n 2. Borra Datos o Informacion\n 3. Corregir Datos o Informacion\n 4. Listado General de acuerdo al numero");
System.out.println(" 5. Listado Ordenado por Titulo\n 6. Buscar por Titulo\n 7. Buscar por el Numero\n 8. Salir");
opcion=leerint("Seleccione su Opcion");
switch (opcion){
case 1:
do {
narchivosaingresar = leerint(" Numero Total de Archivos a Ingresar");
} while (narchivosaingresar < 0 || narchivosaingresar > 1000);
for (int i = 0; i < narchivosaingresar; i++) {
System.out.println("Contenido del Archivo a Ingresar Nº" + (i + 1));
System.out.println("1. Peliculas\n 2. Musica\n 3. Pdf\n 4. Fotografias\n 5. Programacion");
tipo = leerint("Seleccione el Contenido del Archivo");
switch (tipo) {
case 1:
pel[contpel] = leer(i + 1);
contpel++;
break;
case 2:
mus[contmus] = leer2(i + 1);
contmus++;
break;
case 3:
pd[contpdf] = leer3(i + 1);
contpdf++;
break;
case 4:
fot[contfot] = leer4(i + 1);
contfot++;
break;
case 5:
pro[contpro] = leer5(i + 1);
contpro++;
break;
}
}
break;
case 2:
if(contpel+contmus+contpdf+contfot+contpro==0){
System.out.println("No hay datos para borrar");
break;
}
System.out.println("1. Peliculas\n2. Musica\n3. Pdf\n4. Fotografias\n5. Programacion");
tipo=leerint("Seleccione el tipo a borrar");
int num=leerint("Ingrese el numero a borrar");
switch(tipo){
case 1:
if(num>=1 && num<=contpel){
for(int i=num-1;i<contpel-1;i++){
pel[i]=pel[i+1];
}
pel[contpel-1]=null;
contpel--;
System.out.println("Borrado exitoso");
}
break;
case 2:
if(num>=1 && num<=contmus){
for(int i=num-1;i<contmus-1;i++){
mus[i]=mus[i+1];
}
mus[contmus-1]=null;
contmus--;
System.out.println("Borrado exitoso");
}
break;
case 3:
if(num>=1 && num<=contpdf){
for(int i=num-1;i<contpdf-1;i++){
pd[i]=pd[i+1];
}
pd[contpdf-1]=null;
contpdf--;
System.out.println("Borrado exitoso");
}
break;
case 4:
if(num>=1 && num<=contfot){
for(int i=num-1;i<contfot-1;i++){
fot[i]=fot[i+1];
}
fot[contfot-1]=null;
contfot--;
System.out.println("Borrado exitoso");
}
break;
case 5:
if(num>=1 && num<=contpro){
for(int i=num-1;i<contpro-1;i++){
pro[i]=pro[i+1];
}
pro[contpro-1]=null;
contpro--;
System.out.println("Borrado exitoso");
}
break;
}
break;
case 3:
if(contpel+contmus+contpdf+contfot+contpro==0){
System.out.println("No hay datos para corregir");
break;
}
System.out.println("1. Peliculas\n2. Musica\n3. Pdf\n4. Fotografias\n5. Programacion");
tipo=leerint("Seleccione el tipo a corregir");
int numcorr=leerint("Ingrese el numero a corregir");
switch(tipo){
case 1:
if(numcorr>=1 && numcorr<=contpel){
System.out.println("Ingrese nuevos datos:");
pel[numcorr-1]=leer(numcorr);
System.out.println("Corregido exitosamente");
}
break;
case 2:
if(numcorr>=1 && numcorr<=contmus){
System.out.println("Ingrese nuevos datos:");
mus[numcorr-1]=leer2(numcorr);
System.out.println("Corregido exitosamente");
}
break;
case 3:
if(numcorr>=1 && numcorr<=contpdf){
System.out.println("Ingrese nuevos datos:");
pd[numcorr-1]=leer3(numcorr);
System.out.println("Corregido exitosamente");
}
break;
case 4:
if(numcorr>=1 && numcorr<=contfot){
System.out.println("Ingrese nuevos datos:");
fot[numcorr-1]=leer4(numcorr);
System.out.println("Corregido exitosamente");
}
break;
case 5:
if(numcorr>=1 && numcorr<=contpro){
System.out.println("Ingrese nuevos datos:");
pro[numcorr-1]=leer5(numcorr);
System.out.println("Corregido exitosamente");
}
break;
}
break;
case 4:
System.out.println("Elija el listado que desee");
System.out.println(" 1. Peliculas\n 2. Musica\n 3. Pdf's\n 4. Fotografias\n 5. Programacion");
tipo = leerint("Seleccione la lista de su Preferencia");
switch (tipo) {
case 1:
listadopel(pel, contpel);
break;
case 2:
listadomus(mus, contmus);
break;
case 3:
listadopdf(pd, contpdf);
break;
case 4:
listadofot(fot, contfot);
break;
case 5:
listadoprog(pro, contpro);
break;
}
break;
case 5:
if(contpel+contmus+contpdf+contfot+contpro==0){
System.out.println("No hay datos para ordenar");
break;
}
System.out.println("1. Peliculas\n2. Musica\n3. Pdf\n4. Fotografias\n5. Programacion");
tipo=leerint("Seleccione el tipo a ordenar");
switch(tipo){
case 1:
for(int i=0;i<contpel-1;i++){
for(int j=i+1;j<contpel;j++){
if(pel[i].Titulopelicula.compareTo(pel[j].Titulopelicula)>0){
pelicula temp=pel[i];
pel[i]=pel[j];
pel[j]=temp;
}
}
}
listadopel(pel,contpel);
break;
case 2:
for(int i=0;i<contmus-1;i++){
for(int j=i+1;j<contmus;j++){
if(mus[i].Titulomusica.compareTo(mus[j].Titulomusica)>0){
musica temp=mus[i];
mus[i]=mus[j];
mus[j]=temp;
}
}
}
listadomus(mus,contmus);
break;
case 3:
for(int i=0;i<contpdf-1;i++){
for(int j=i+1;j<contpdf;j++){
if(pd[i].Titulopdf.compareTo(pd[j].Titulopdf)>0){
pdf temp=pd[i];
pd[i]=pd[j];
pd[j]=temp;
}
}
}
listadopdf(pd,contpdf);
break;
case 4:
for(int i=0;i<contfot-1;i++){
for(int j=i+1;j<contfot;j++){
if(fot[i].Titulofoto.compareTo(fot[j].Titulofoto)>0){
foto temp=fot[i];
fot[i]=fot[j];
fot[j]=temp;
}
}
}
listadofot(fot,contfot);
break;
case 5:
for(int i=0;i<contpro-1;i++){
for(int j=i+1;j<contpro;j++){
if(pro[i].Tituloprograma.compareTo(pro[j].Tituloprograma)>0){
programa temp=pro[i];
pro[i]=pro[j];
pro[j]=temp;
}
}
}
listadoprog(pro,contpro);
break;
}
break;
case 6:
if(contpel+contmus+contpdf+contfot+contpro==0){
System.out.println("No hay datos para buscar");
break;
}
String buscartitulo=leerstring("Ingrese el titulo a buscar");
boolean encontrado=false;
for(int i=0;i<contpel;i++){
if(pel[i].Titulopelicula.toLowerCase().contains(buscartitulo.toLowerCase())){
System.out.println("Pelicula "+(i+1)+": "+pel[i].Titulopelicula);
encontrado=true;
}
}
for(int i=0;i<contmus;i++){
if(mus[i].Titulomusica.toLowerCase().contains(buscartitulo.toLowerCase())){
System.out.println("Musica "+(i+1)+": "+mus[i].Titulomusica);
encontrado=true;
}
}
for(int i=0;i<contpdf;i++){
if(pd[i].Titulopdf.toLowerCase().contains(buscartitulo.toLowerCase())){
System.out.println("PDF "+(i+1)+": "+pd[i].Titulopdf);
encontrado=true;
}
}
for(int i=0;i<contfot;i++){
if(fot[i].Titulofoto.toLowerCase().contains(buscartitulo.toLowerCase())){
System.out.println("Foto "+(i+1)+": "+fot[i].Titulofoto);
encontrado=true;
}
}
for(int i=0;i<contpro;i++){
if(pro[i].Tituloprograma.toLowerCase().contains(buscartitulo.toLowerCase())){
System.out.println("Programa "+(i+1)+": "+pro[i].Tituloprograma);
encontrado=true;
}
}
if(!encontrado) System.out.println("No encontrado");
break;
case 7:
if(contpel+contmus+contpdf+contfot+contpro==0){
System.out.println("No hay datos para buscar");
break;
}
System.out.println("1. Peliculas\n2. Musica\n3. Pdf\n4. Fotografias\n5. Programacion");
tipo=leerint("Seleccione el tipo");
int numbus=leerint("Ingrese el numero a buscar");
switch(tipo){
case 1:
if(numbus>=1 && numbus<=contpel){
System.out.println(pel[numbus-1].Titulopelicula+", "+pel[numbus-1].Detallepelicula+", "+pel[numbus-1].Generopelicula);
}
break;
case 2:
if(numbus>=1 && numbus<=contmus){
System.out.println(mus[numbus-1].Titulomusica+", "+mus[numbus-1].Detallemusica+", "+mus[numbus-1].Generomusica);
}
break;
case 3:
if(numbus>=1 && numbus<=contpdf){
System.out.println(pd[numbus-1].Titulopdf+", "+pd[numbus-1].Detallepdf+", "+pd[numbus-1].Generopdf);
}
break;
case 4:
if(numbus>=1 && numbus<=contfot){
System.out.println(fot[numbus-1].Titulofoto+", "+fot[numbus-1].Detallefoto+", "+fot[numbus-1].Generofoto);
}
break;
case 5:
if(numbus>=1 && numbus<=contpro){
System.out.println(pro[numbus-1].Tituloprograma+", "+pro[numbus-1].Detalleprograma+", "+pro[numbus-1].Generoprograma);
}
break;
}
break;
}
} while (opcion != 8);
System.out.println("Gracias por su preferencia");
}
public static int leerint(String k)throws IOException
{
BufferedReader w=new BufferedReader(new InputStreamReader(System.in));
System.out.println(k);
int aux=Integer.parseInt(w.readLine());
return aux;
}
public static String leerstring(String k)throws IOException
{
BufferedReader w=new BufferedReader(new InputStreamReader(System.in));
System.out.println(k);
String aux=w.readLine();
return aux;
}
public static pelicula leer(int t)throws IOException
{
pelicula aux1=new pelicula();
BufferedReader w=new BufferedReader(new InputStreamReader(System.in));
System.out.println("Ingrese el titulo de la pelicula ");
aux1.Titulopelicula=w.readLine();
System.out.println("Ingrese detalles de la misma ");
aux1.Detallepelicula=w.readLine();
System.out.println("Ingrese el genero de la misma ");
aux1.Generopelicula=w.readLine();
return (aux1);
}
public static musica leer2(int t)throws IOException
{
musica aux2=new musica();
BufferedReader w=new BufferedReader(new InputStreamReader(System.in));
System.out.println("Ingrese el titulo de la cancion ");
aux2.Titulomusica=w.readLine();
System.out.println("Ingrese detalles de la cancion ");
aux2.Detallemusica=w.readLine();
System.out.println("Ingrese el genero de la cancion ");
aux2.Generomusica=w.readLine();
return (aux2);
}
public static pdf leer3(int t)throws IOException
{
pdf aux3=new pdf();
BufferedReader w=new BufferedReader(new InputStreamReader(System.in));
System.out.println("Ingrese el titulo del archivo PDF ");
aux3.Titulopdf=w.readLine();
System.out.println("Ingrese detalles del archivo PDF ");
aux3.Detallepdf=w.readLine();
System.out.println("Ingrese el tipo de archivo PDF (Libro, Revista, Periodico, etc.) ");
aux3.Generopdf=w.readLine();
return (aux3);
}
public static foto leer4(int t)throws IOException
{
foto aux4=new foto();
BufferedReader w=new BufferedReader(new InputStreamReader(System.in));
System.out.println("Ingrese el titulo de la foto ");
aux4.Titulofoto=w.readLine();
System.out.println("Ingrese detalles de la foto ");
aux4.Detallefoto=w.readLine();
System.out.println("Ingrese el estilo de la foto (Retrato, Paisaje, Varios) ");
aux4.Generofoto=w.readLine();
return (aux4);
}
public static programa leer5(int t)throws IOException
{
programa aux5=new programa();
BufferedReader w=new BufferedReader(new InputStreamReader(System.in));
System.out.println("Ingrese el nombre del archivo/programa ");
aux5.Tituloprograma=w.readLine();
System.out.println("Ingrese detalles del archivo/programa ");
aux5.Detalleprograma=w.readLine();
System.out.println("Ingrese el tipo de archivo/programa(Tutorial, programa, instalador, etc.) ");
aux5.Generoprograma=w.readLine();
return (aux5);
}
public static void listadopel (pelicula z[],int ta)
{
for(int i=0;i<ta;i++)
{
System.out.println("Numero "+(i+1)+" => "+z[i].Titulopelicula+", "+z[i].Detallepelicula+", "+z[i].Generopelicula);
}
}
public static void listadomus (musica z[],int ta)
{
for(int i=0;i<ta;i++)
{
System.out.println("Numero "+(i+1)+" => "+z[i].Titulomusica+", "+z[i].Detallemusica+", "+z[i].Generomusica);
}
}
public static void listadopdf (pdf z[],int ta)
{
for(int i=0;i<ta;i++)
{
System.out.println("Numero "+(i+1)+" => "+z[i].Titulopdf+", "+z[i].Detallepdf+", "+z[i].Generopdf);
}
}
public static void listadofot (foto z[],int ta)
{
for(int i=0;i<ta;i++)
{
System.out.println("Numero "+(i+1)+" => "+z[i].Titulofoto+", "+z[i].Detallefoto+", "+z[i].Generofoto);
}
}
public static void listadoprog (programa z[],int ta)
{
for(int i=0;i<ta;i++)
{
System.out.println("Numero "+(i+1)+" => "+z[i].Tituloprograma+", "+z[i].Detalleprograma+", "+z[i].Generoprograma);
}
}
}