package onetomany.Rooms;


import onetomany.Rooms.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import javax.transaction.Transactional;

/**
 *
 * @author Bradley Gaines
 *
 */

public interface RoomRepository extends JpaRepository<Room, Long> {
    Room findById(int id);

    @Transactional
    void deleteById(int id);
}
