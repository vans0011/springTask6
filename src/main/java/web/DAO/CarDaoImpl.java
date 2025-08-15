package web.DAO;

import org.springframework.stereotype.Repository;
import web.model.Car;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;


@Repository
public class CarDaoImpl implements CarDAO {
    private static List<Car> carList = new ArrayList<>();

    public static List<Car> CreatedCarList(){
        carList.add(new Car("Ford", 1, 100));
        carList.add(new Car("KIA", 2 , 110));
        carList.add(new Car("YAZ",100,5));
        carList.add(new Car("Hyundai",3,112));
        carList.add(new Car("Tayota",5,140));

        return carList;
    }

    @Override
    public List<Car> getCars(int count) {
        if(count ==0){
            return CreatedCarList();
        }else{
            return CreatedCarList().stream().limit(count).collect(Collectors.toList());
        }


    }
}
