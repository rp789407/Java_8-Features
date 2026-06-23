package com.raj.genericInterface;

@FunctionalInterface
public interface Test<T,U>

//T-Type - it should be generic type
{
	//void add(T x, T y);
	
	void fun(T t,U u);
	//Internal Method for type
	//void add(Integer x, Integer y);
	
	//void add(Float x, Float y);
	
	
	

}
