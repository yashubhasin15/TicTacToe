package model;

public interface Board {
    char getCell(Cell cell);
    void setCell(Cell cell, char symbol);
    void display();
    int getRows();
    int getCols();

}
