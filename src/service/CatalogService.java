package service;

import java.util.ArrayList;

import model.Bed;
import model.Chair;
import model.FurnitureItem;
import model.Sofa;
import model.Table;

// This class creates the furniture catalog for the program.
public final class CatalogService {

    // Private constructor prevents objects from being created from this utility class.
    private CatalogService() {
    }

    // Static method that creates and returns the furniture catalog.
    public static ArrayList<FurnitureItem> createCatalog() {
        ArrayList<FurnitureItem> catalog = new ArrayList<>();
        catalog.add(new Chair());
        catalog.add(new Table());
        catalog.add(new Sofa());
        catalog.add(new Bed());
        return catalog;
    }
}