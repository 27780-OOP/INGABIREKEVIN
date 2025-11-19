package _27780.q3;

import java.text.SimpleDateFormat;
import java.util.Date;

public class Entity {
    private final int id;
    private final Date createdDate;
    private final Date updatedDate;
    private final SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

    public Entity(int id, Date createdDate, Date updatedDate) {
        if (id <= 0) {
            throw new TaxDataException("Id must be greater than 0");
        }
        if (createdDate == null || updatedDate == null) {
            throw new TaxDataException("Dates must not be null");
        }
        this.id = id;
        this.createdDate = new Date(createdDate.getTime());
        this.updatedDate = new Date(updatedDate.getTime());
    }

    public int getId() {
        return id;
    }

    public Date getCreatedDate() {
        return new Date(createdDate.getTime());
    }

    public Date getUpdatedDate() {
        return new Date(updatedDate.getTime());
    }

    @Override
    public String toString() {
        return "Entity{" +
                "id=" + id +
                ", createdDate=" + formatter.format(createdDate) +
                ", updatedDate=" + formatter.format(updatedDate) +
                '}';
    }
}

