package com.filecomparator.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * Represents a table with rows and cells.
 */
public class Table {

    private final List<List<String>> rows;

    public Table() {
        this.rows = new ArrayList<>();
    }

    public void addRow(List<String> row) {
        this.rows.add(new ArrayList<>(row));
    }

    public List<List<String>> getRows() {
        return new ArrayList<>(rows);
    }

    public int getRowCount() {
        return rows.size();
    }

    public int getColumnCount() {
        if (rows.isEmpty()) {
            return 0;
        }
        return rows.get(0).size(); // Assumes a non-ragged table
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Table table = (Table) o;
        return Objects.equals(rows, table.rows);
    }

    @Override
    public int hashCode() {
        return Objects.hash(rows);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Table (").append(getRowCount()).append("x").append(getColumnCount()).append("):\n");
        for (List<String> row : rows) {
            String rowStr = row.stream()
                               .map(cell -> cell == null ? "" : cell)
                               .collect(Collectors.joining(" | "));
            sb.append("| ").append(rowStr).append(" |\n");
        }
        return sb.toString();
    }
}
