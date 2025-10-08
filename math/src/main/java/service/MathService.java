package service;

import org.springframework.stereotype.Service;

@Service
public class MathService {
    public int add( int a, int b) {
        return a+b;
    }
    public int sub( int b, int a) {
        return a-b;
    }
    public int mul( int a, int b) {
        return a*b;
    }
    public int div( int a, int b) {
        return a/b;
    }
}
