/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alien07.HMartinezProgramacionNCapasMaven.ML;

import java.util.List;

/**
 *
 * @author Alien 7
 */
public class Result<T>{
    
    public boolean correct;
    public String errorMessage;
    public Exception ex;
    public T object; //Devolver informacion de UN solo registro
    public List<T> objects; //Devolver informacion de MAS DE UN registro
    
}
