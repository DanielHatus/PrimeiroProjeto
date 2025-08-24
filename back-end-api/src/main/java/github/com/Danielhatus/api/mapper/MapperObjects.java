package github.com.Danielhatus.api.mapper;

import com.github.dozermapper.core.DozerBeanMapperBuilder;
import com.github.dozermapper.core.Mapper;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MapperObjects {

Mapper mapper= DozerBeanMapperBuilder.buildDefault();

 public  <O,D> D mapperObject(O origin,Class<D> destination){
   return mapper.map(origin,destination);
 }

 public <O,D> List<D> mapperListObject (List<O> listOrigin,Class<D> destinationCopy){
     List<D> list=new ArrayList<D>();
     for(O object:listOrigin){
         list.add(mapper.map(object,destinationCopy));
     }
     return list;
 }


}
