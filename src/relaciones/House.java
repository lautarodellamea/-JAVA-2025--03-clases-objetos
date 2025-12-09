package relaciones;

public class House {

    // crar ciertas cosas como por ejemplo Room antes de crear la casa se denomina asociacion
    // a la hora de modelar una casa necesitamos ciertas propiedades para esta, una casa se compone de habitaciones
    // y no de dueño, entonces este tipod e relaciones serian fuerte ya que si destruimos las habitaciones
    // destruimos una casa en particular
    private Room room;//composición
    private Door door;//composición

    // relacion entre el propietario y la casa: relacion debil uno puede existir independiente del otro
    // si destruyo la casa, no destruyo al propietario, este puede estar asociado a otra casa
    private Owner owner;//asociación

    public House(Room room, Door door, Owner owner) {
        this.room = room;
        this.door = door;
        this.owner = owner;
    }

    @Override
    public String toString() {
        return "House{" +
                "room=" + room +
                ", door=" + door +
                ", owner=" + owner +
                '}';
    }
}