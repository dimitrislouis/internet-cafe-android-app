package gr.softeng.team14.dao;

import gr.softeng.team14.domain.Owner;

public interface OwnerDAO extends DAO<Owner> {
    Owner findByUsername(String username);
}