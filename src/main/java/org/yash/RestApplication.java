package org.yash;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;
import java.util.Set;

import org.yash.resource.AuthorResource;
import org.yash.resource.BookResource;
import org.yash.exception.GenericExceptionMapper;

@ApplicationPath("/api")
public class RestApplication extends Application {

    @Override
    public Set<Class<?>> getClasses() {
        return Set.of(
                TestResource.class,
                AuthorResource.class,
                BookResource.class,
                GenericExceptionMapper.class
        );
    }
}
