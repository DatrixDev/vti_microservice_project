package com.vti.department_service.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.util.Date;
import java.util.List;

@Entity
@AllArgsConstructor
@Getter
@Setter
@NoArgsConstructor
@Table(name="department")
public class Department {
    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "name",length = 100, nullable = false,unique = true)
    private String name;

    @Column(name = "total_member")
    private int totalMember;

    @Column(name = "type", nullable = false)
    @Enumerated(EnumType.STRING)
    private DepartmentType type;

    @Column(name = "created_at", columnDefinition = "TIMESTAMP DEFAULT CURRENT_TIMESTAMP")
    @CreationTimestamp
    private Date createAt;

    @OneToMany(mappedBy = "department")
    private List<Account> accounts;


    public enum DepartmentType {
        DEV, TEST, SCRUM_MASTER, PM ;

        public static DepartmentType toEnum(String type){
            for (DepartmentType item: values()){
                if(item.toString().equals(type))
                    return item;
            }
            return null;
        }

    }
}
