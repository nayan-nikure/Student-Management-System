package Student.Management.System.Controller;

import Student.Management.System.DTO.PropertyDto.PropertyRequestDto;
import Student.Management.System.Entity.Product;
import Student.Management.System.Entity.Property;
import Student.Management.System.Service.PropertyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Property")
public class propertyController {
    @Autowired
    private PropertyService propertyService;

    @PostMapping("/createProperty")
    public ResponseEntity<Property> createProperty(@RequestBody PropertyRequestDto propertyRequestDto) {
        Property savedProerty = propertyService.createproperty(propertyRequestDto);
        return new ResponseEntity<>(savedProerty, HttpStatus.CREATED);
    }

    @GetMapping("/getAllProperty")
    public ResponseEntity<List<Property>> getAllProperty(){
        List<Property>properties=propertyService.getAllProperty();
        List<Property> Property = List.of();
        return new ResponseEntity<>(Property,HttpStatus.OK);
    }

    @PutMapping("/upadate{id}")
    public ResponseEntity<Property> updateProperty(@PathVariable Long Id ,@RequestBody PropertyRequestDto propertyRequestDto){
        Property updateProperty = propertyService.updateProperty( Id,propertyRequestDto);
        return new ResponseEntity<>(updateProperty,HttpStatus.OK);
    }
    @DeleteMapping("/delete{id}")
    public ResponseEntity<Property> deleteProperts(@RequestBody Long Id,@RequestBody PropertyRequestDto propertyRequestDto) {
        Property deleteProperty = propertyService.deleteProperty(Id, propertyRequestDto);
        Property updateProperty = null;
        return new ResponseEntity<>(updateProperty, HttpStatus.OK);
    }
}
