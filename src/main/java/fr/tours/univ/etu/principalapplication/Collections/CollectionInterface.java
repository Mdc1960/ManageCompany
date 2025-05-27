package fr.tours.univ.etu.principalapplication.Collections;

import fr.tours.univ.etu.principalapplication.Iterators.IteratorInterface;

public interface CollectionInterface {
    int size();
    IteratorInterface createIterator();
}
