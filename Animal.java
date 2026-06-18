import java.util.*;
import java.io.*;
class Animal
{
void walk()
{
System.out.printf("i can walk/n");
}
}
class Bird extends Animal
{
void fly()
{
System.out.printf("i cna fly!");
}
public static void main(String Args[])
{
Bird b=new Bird();
b.walk();
b.fly();
}
}
