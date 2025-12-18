package Student.Management.System.Service;

import Student.Management.System.DTO.PropertyDto.PropertyRequestDto;
import Student.Management.System.Entity.Property;
import Student.Management.System.Repository.PropertyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PropertyService {
    @Autowired
    private PropertyRepository propertyRepository;


    public Property createproperty(PropertyRequestDto propertyRequestDto) {
        Property property1=new Property();
        property1.setId(propertyRequestDto.getId());
        property1.setTitle(propertyRequestDto.getTitle());
        property1.setType(propertyRequestDto.getType());
        property1.setCity(propertyRequestDto.getCity());
        property1.setAddress(propertyRequestDto.getAddress());
        return propertyRepository.save(property1);
    }

    public List<Property> getAllProperty() {
        return propertyRepository.findAll();
    }

    public Property updateProperty(Long id, PropertyRequestDto propertyRequestDto) {
        Property property1=propertyRepository.findById(id).orElseThrow(()->new RuntimeException("property is not found"));
        property1.setId(propertyRequestDto.getId());
        property1.setTitle(propertyRequestDto.getTitle());
        property1.setType(propertyRequestDto.getType());
        property1.setCity(propertyRequestDto.getCity());
        property1.setAddress(propertyRequestDto.getAddress());
        return propertyRepository.save(property1);

    }

    public Property deleteProperty(Long id, PropertyRequestDto propertyRequestDto) {
        Property property= propertyRepository.findById(id).orElseThrow(()->new RuntimeException("Proprty is not found"));
        propertyRepository.delete(property);
        return property;

    }
}
