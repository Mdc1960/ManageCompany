                                JAVA PROJECT 2024-2025

                          PRINCIPAL AND POINTING APPLICATION

Author : SUPER CODEURS.

Authors Name : - Mamadou Djiguissemin COULIBALY
               - El hatri Ayoub
               - Hachelef Mohamed
               - Atouf Yahya
               - Guenang Nkinndi Yvan Junior

    The project we developed consists of two different applications. The first one is our Principal Application which
will manage our company, its department, its employees and employees attendances (Pointing). The second one is our
Pointing Application which will allows all employees to notify their check in/out to Principal Application.
To use our Principal Application, you have to first authenticate yourself by providing the following login information :
- username : admin
- password : admin
After a successful authentication, you can access the Principal Application interface and manage company data. On this
interface, you can create, delete and update a department or employee. You can also see all employees pointing (check in/out)
and manage them. In order to receive employees pointing from the Pointing Application, you have to establish the connexion
between the Principal Application and the Pointing Application by providing a valid IP address and port number for
both applications. For this purpose, you have to click on Settings in both application, you have to start
with the Principal Application settings first and then the Pointing Application one, and configure connexion information.
Example for settings configuration :
if you run our two application on the same computer you can provide the following information to establish the connexion :
    - IP address : localhost
    - Port       : Number greater than zero ( i.e : 1,2,....)
if you run our two applications on different computer, you have to make sure :
    - The two computers use the same Wi-Fi connexion
    - Find the IP address of the computer on which you run the Principal Application
    - Once you find the IP address, use it on both applications settings and provide a valid port number.
When it is not possible to establish connexion between the two applications, the employees pointing are serialized locally
inside a file and once the connexion is established, this file is deserialized and its contents are sent to Principal Application.
To run the jar of the two application, you have to execute these command in terminal :
 - PrincipalApplication : java \
                          --module-path /path/to/javafx-sdk-24/lib \
                          --add-modules javafx.controls,javafx.fxml \
                          -jar PrincipalApplication.jar
 - PointeuseApplication : java \
                          --module-path /path/to/javafx-sdk-24/lib \
                          --add-modules javafx.controls,javafx.fxml \
                          -jar PointeuseApplication.jar


