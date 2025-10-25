import javax.lang.model.element.Name

fun main()
{
    //1
    var spisok = listOf(1,2,3,4,5,6,8,9,1,2,1,4)
        var result = mutableListOf<Int>()

    for (i in spisok)
    {
        if(i == 0 )
        {
            result.add(spisok[i])
        }
        else if (spisok[i] > spisok[i-1])
        {
            result.add(spisok[i])
        }


    }
    println("Исходный список: ${spisok}")
    println("Результат: ${result}")
    //2

    var spisok1 = listOf(1,2,3,4,5,6,7,8,9,1,2)
    var spisok2 = listOf(1,11,3,4,2,6,7,3,9,1,4)

    var set1 = spisok1.toSet()
    var set2 = spisok2.toSet()

    var cm = set1.intersect(set2).sorted()

    println("$spisok1")
    println("$spisok2")
    println("$cm")



}