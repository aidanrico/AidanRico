package unit8.TemperatureConverter;

public class TemperatureConverterCalculator 
{
	//F to C
	public double convertFtoC(double F) 
	{
		double C = (F - 32.0) * 5.0/9.0;
		return C;
	}
	
	
	//F to K
	public double convertFtoK(double F) 
	{
		double K = convertFtoC(F) + 273.15;
		return K;
	}
	//C to K
	public double convertCtoK(double C) 
	{
		double K = C + 273.15;
		return K;
		
	}
	//C to F
	public double convertCtoF(double C) 
	{
		double F = (C * 9.0/5.0) + 32.0;
		return F;
		
	}
	//K to C
	public double convertKtoC(double K) 
	{
		double C = K - 273.15;
		return C;
		
	}
	//K to F
	public double convertKtoF(double K) 
	{ 
        double C = convertKtoC(K);
        double F = convertCtoF(C);
        return F;
    }
}