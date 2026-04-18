package com.epam.handler;


import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

/*
 * This is a Spring Boot application that serves as an AWS Lambda handler. 
 * It can be used to create a serverless application that can be deployed on AWS Lambda. 
 * The main method is the entry point of the application, 
 * and it will start the Spring Boot application when executed. 
 * You can add your Lambda handler logic in this class or create separate classes for handling different Lambda functions.
 */

public class AwsLambdaHandlerApplication implements RequestHandler<Object,String>{

	@Override
	public String handleRequest(Object input, Context context) {
		// TODO Auto-generated method stub
		return "Hi I am Ramya and I am working on AWS Lambda Handler Function";
	}
	

}
