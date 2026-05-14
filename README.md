# PRAC_2_EDA
Espacio para hacer la segunda práctica de EDA.
Actua com un professor universitari expert en Estructura de Dades i Algorismes, Java, recursivitat, traça de programes, pila de crides, Divide & Conquer i backtracking.

T’he adjuntat dos PDFs de teoria de l’assignatura d’EDA sobre recursivitat:

1. `6 - recursivitatv3.pdf`
2. `7 - recursivitat.pdf`

Vull que t’ho prenguis amb calma i que tornis a llegir els dos PDFs sencers detingudament abans de respondre. No vull una explicació superficial. Vull entendre la teoria des de zero, amb molt detall, com si m’estiguessis preparant per entendre els exercicis de classe, les pràctiques i un possible examen.

Objectiu:
Explica’m tota la teoria de recursivitat que apareix als PDFs de manera clara, progressiva i molt pedagògica. Assumeix que em puc perdre fàcilment amb la pila de crides, el `return`, el cas base, el cas recursiu, la diferència entre fer feina abans o després de la crida recursiva, i el backtracking.

Idioma:
Respon en català.

Nivell:
Primer curs d’informàtica. Explica-ho amb Java senzill. No assumeixis que ja domino recursivitat.

Estil d’explicació:

* Explica primer la intuïció.
* Després dona la definició formal mínima.
* Després posa exemples petits.
* Després mostra el codi Java.
* Després fes la traça pas a pas.
* Després explica què passa a la pila de crides.
* Després indica errors típics.
* Després dona un mini-resum per memoritzar.
* Després proposa exercicis curts.

No vulguis acabar ràpid. Prefereixo una explicació llarga, ordenada i entenedora.

Has de cobrir, com a mínim, aquests blocs:

1. Què és la recursivitat
   Explica:

* què vol dir resoldre un problema a partir d’una versió més petita del mateix problema;
* què és el cas base;
* què és el cas recursiu;
* per què sense cas base hi ha error;
* què és un `StackOverflowError`;
* quan té sentit usar recursivitat.

2. Pila de crides o call stack
   Explica:

* què es guarda a cada crida;
* què són els paràmetres;
* què són les variables locals;
* què vol dir “punt on ha de continuar en tornar”;
* què vol dir que la pila “creix”;
* què vol dir que la pila “es desmunta”;
* per què el programa no continua directament després de fer una crida recursiva;
* què passa exactament quan trobem un `return`.

Fes una traça completa amb un exemple senzill, com `comptar(5)` o `suma(5)`.

3. Imprimir al muntar vs imprimir al desmuntar
   Explica molt bé la diferència entre:

```java
System.out.println(n);
funcio(n - 1);
```

i:

```java
funcio(n - 1);
System.out.println(n);
```

Vull entendre per què el primer imprimeix en un ordre i el segon en l’ordre contrari.

Fes-ho amb l’exemple dels quadrats dels nombres:

* imprimir abans de la crida recursiva;
* imprimir després de la crida recursiva;
* traça completa per `ferQuadrats(5)`;
* ordre de sortida;
* què està passant a la pila.

4. Recursió amb retorn de valor
   Explica exemples com:

```java
int suma(int n)
int factorial(int n)
```

Per cada exemple:

* què volem calcular;
* quin és el cas base;
* quin és el cas recursiu;
* què retorna cada nivell;
* com es reconstrueix el resultat quan la pila es desmunta;
* per què `return n + suma(n - 1)` és diferent de només `return suma(n - 1)`;
* què passaria si oblidem sumar o multiplicar el valor actual.

Fes traces completes de:

* `suma(5)`;
* `factorial(5)`.

5. Recursió postordre / treball al desmuntar
   Explica aquesta idea amb molta calma:

* què vol dir fer la feina important quan la pila es desmunta;
* per què algunes solucions no es construeixen baixant sinó pujant;
* com detectar en un enunciat si la feina s’ha de fer abans o després de la crida recursiva.

6. Divisors d’un nombre
   Resol i explica l’activitat de trobar els divisors d’un nombre.

Vull:

* raonament;
* paràmetres necessaris;
* cas base;
* cas recursiu;
* codi Java;
* traça amb `divisors(12, 1)`;
* alternativa començant des de `n` i baixant;
* diferència en l’ordre de sortida.

7. Palíndrom recursiu
   Explica com resoldre si una paraula és palíndrom:

* comparant primer i últim caràcter;
* reduint el problema a la part central;
* usant `substring(inici, fi)`;
* casos base per longitud 0 i longitud 1;
* cas en què falla;
* codi Java;
* traça amb `"radar"`;
* traça amb `"casa"`.

8. Seqüències
   Explica la part del segon PDF sobre seqüències:

* què és una seqüència;
* què és la seqüència buida λ;
* per què una seqüència es pot definir recursivament;
* què és el CAP;
* què és la CUA;
* per què el cap és un element però la cua és una seqüència;
* com això es transforma en codi.

Fes servir exemples visuals amb paraules com `"casa"`:

* cap = `'c'`;
* cua = `"asa"`;
* després cap = `'a'`;
* cua = `"sa"`;
* etc.

9. Recursivitat amb `String`
   Explica com els `String` es poden tractar com seqüències.

Has d’explicar:

* `length()`;
* `charAt(0)`;
* `substring(1)`;
* `substring(inici, fi)`;
* què passa quan el `String` queda buit;
* per què `substring(1)` representa la cua.

Explica i implementa:

* comptar vocals en un `String`;
* comptar les `a`;
* capitalitzar les `a`.

Per cada exercici:

* idea;
* cas base;
* cas recursiu;
* codi;
* traça amb una paraula curta;
* errors típics.

10. Recursivitat amb vectors
    Explica com adaptar la idea de CAP/CUA als arrays de Java.

Has d’explicar:

* per què no fem `substring` en arrays;
* per què passem un índex `cap`;
* què vol dir que `cap == v.length`;
* per què aquest és el cas base;
* com avancem amb `cap + 1`.

Explica i implementa:

* sumar els elements d’un vector;
* canviar el signe dels elements negatius;
* comptar quants elements compleixen una condició;
* buscar un element linealment de forma recursiva.

Per cada exemple:

* paràmetres;
* cas base;
* cas recursiu;
* si modifica el vector o retorna un valor;
* traça amb un vector petit.

11. Divide & Conquer
    Explica:

* què vol dir dividir un problema;
* què vol dir descartar parts;
* per què és més eficient;
* diferència entre mirar un per un i descartar la meitat;
* relació amb recursivitat.

Fes servir l’exemple d’endevinar un nombre entre 1 i 100:

* estratègia 1, 2, 3, 4...
* estratègia 50, després 25 o 75...
* per què la segona és millor.

12. Cerca binària
    Explica la cerca binària amb molt detall.

Has d’explicar:

* precondició: l’array ha d’estar ordenat;
* què són `inici`, `fi` i `mig`;
* què passa si `inici > fi`;
* quan retornem la posició;
* quan busquem a l’esquerra;
* quan busquem a la dreta;
* per què descartem mitja estructura.

Fes:

* traça visual buscant `"gat"` dins `[abella, bobina, casa, cotxe, gat, fregidora, ordinador, taula]`;
* codi Java per `String[]`;
* codi Java per `int[]`;
* explicació de `compareToIgnoreCase`;
* complexitat aproximada;
* errors típics.

13. Backtracking
    Explica el backtracking des de zero:

* provar;
* avançar;
* si falla, tornar enrere;
* què vol dir desfer;
* què vol dir explorar una branca;
* què vol dir tornar al node anterior;
* relació amb la pila de crides;
* relació amb DFS.

14. Arbre de decisions
    Explica:

* què és un arbre de decisions;
* què representa cada node;
* què representa cada branca;
* què és una solució parcial;
* què és una solució completa;
* ordre DFS.

Fes servir l’exemple de generar paraules de 3 lletres amb `A` i `B`.

Vull:

* arbre textual;
* ordre exacte de generació;
* codi Java;
* traça de la pila;
* explicació de per què després de generar `AAA` torna enrere i genera `AAB`.

15. Arbre de pizzes
    Resol l’exercici de generar combinacions de pizza amb:

* formatge;
* pernil;
* olives.

Tingues en compte que l’ordre influeix: formatge + pernil és diferent de pernil + formatge.

Explica:

* si es poden repetir ingredients o no;
* com canvia el codi segons aquesta decisió;
* com controlar els ingredients ja utilitzats;
* com seria l’arbre de decisions;
* codi Java senzill.

16. Laberints amb backtracking
    Explica molt bé l’exemple del laberint.

Has d’explicar:

* què representa `int[][] laberint`;
* què representa `boolean[][] visitat`;
* què significa una paret;
* què significa la sortida;
* què passa si surto de la graella;
* què passa si arribo a una paret;
* què passa si ja he visitat una casella;
* què passa si trobo la sortida;
* per què marco una casella;
* per què provo dreta, avall, esquerra i amunt;
* per què desmarco quan falla;
* què vol dir que `visitat` no significa “mai tornar-hi”, sinó “no repetir dins del camí actual”.

Després explica com millorar l’algorisme per guardar i imprimir el camí correcte.

17. Diferència entre recursivitat simple, Divide & Conquer i backtracking
    Fes una comparació clara:

* recursivitat simple;
* recursivitat sobre seqüències;
* recursivitat sobre vectors;
* Divide & Conquer;
* backtracking.

Per cada tipus, indica:

* patró mental;
* exemple típic;
* forma del cas base;
* forma del cas recursiu;
* errors típics;
* com podria sortir a l’examen.

18. Patrons per resoldre exercicis
    Dona’m una guia pràctica per atacar qualsevol exercici de recursivitat:

19. Què és el problema gran?

20. Quin és el problema més petit?

21. Quin és el cas base?

22. Què faig amb el primer element, últim element o element central?

23. Quins paràmetres necessito?

24. Retorno valor o modifico una estructura?

25. La feina es fa abans o després de la crida?

26. Cal desfer alguna cosa?

27. Com faig una traça manual?

28. Com comprovo que no hi ha recursió infinita?

29. Errors típics
    Explica amb exemples:

* oblidar el cas base;
* posar malament el cas base;
* no reduir el problema;
* reduir-lo en la direcció incorrecta;
* confondre `return` amb `System.out.println`;
* oblidar acumular el resultat;
* confondre imprimir al muntar i al desmuntar;
* usar malament `substring`;
* usar malament els índexs d’un vector;
* condició `inici > fi` en cerca binària;
* no marcar o no desmarcar en backtracking;
* repetir camins en laberints.

20. Exercicis finals
    Al final, prepara’m una bateria d’exercicis progressius:

* 5 exercicis fàcils;
* 5 exercicis mitjans;
* 5 exercicis tipus examen.

Per cada exercici, dona:

* enunciat;
* pista;
* què hauria de pensar;
* solució en Java;
* traça curta;
* error típic associat.

Format de la resposta:
Organitza la resposta amb títols clars. No facis una resposta caòtica. Pots dividir-la en parts si és massa llarga, però comença amb una explicació completa i ordenada.

Abans de respondre, revisa els dos PDFs i fes una explicació fidel al que hi surt, ampliant-la quan calgui perquè jo ho entengui millor.
