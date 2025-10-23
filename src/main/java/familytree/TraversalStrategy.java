package familytree;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.*;
public abstract class TraversalStrategy {
    public abstract void traverseAndPrint(Person start, int maxGen, boolean isAncestors);
}
