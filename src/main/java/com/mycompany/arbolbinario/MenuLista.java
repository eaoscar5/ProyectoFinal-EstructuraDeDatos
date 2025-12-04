/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolbinario;

/**
 *
 * @author Shiny
 */
public class MenuLista 
{
  private nodo inicio;
    
    public MenuLista()
    {
        inicio = null;
    }
    
    public void Add(int v)
    {
        nodo nuevo = new nodo(v);
        
        if (inicio == null)
            inicio = nuevo;
        else 
        {
            nodo act = inicio;
            while(act.sig != null)
            {
                act = act.sig;
            }
            act.sig = nuevo;
        }
    }
    public void Print()
    {
        if(inicio == null)
            System.out.println("No hay nodos en la lista.");
        else 
        {
            nodo act = inicio;
            while(act != null)
            {
                System.out.println(act.valor);
                act = act.sig;
            }
        }
    }
    public int Find(int pos)
    {
       if (inicio == null)
        {
            return -1;
        }
       else 
        {
            nodo act = inicio;
            
            for (int i = 0; i < pos; i++)
            {
                if (act.sig == null) 
                {
                    return -1;
                }
                
                act = act.sig;
            }
            
            return act.valor;
        }
    }
    
    public int Count()
    {
        
        int i = 0;
        
        if (inicio == null)
        {
            return 0;
        }
        else 
        {
            nodo act = inicio;
            
            while (act != null)
            {
                act = act.sig;
                
                i++;
            }
            
            return i;
        }
    }
    public int FindValue(int valor)
    {
        
        int i = 0;
        
        if (inicio == null)
            return -1;
        else 
        {
            nodo act = inicio;
            
            while (act != null && act.valor != valor)
            {
                act = act.sig;
                i++;
            }
            
            if (act == null)
                return -1;
            else
                return i;
        }
    }
    public boolean Change(int pos, int NewVal)
    {
        if (inicio == null)
            return false;
        else 
        {
            nodo act = inicio;
            
            for (int i = 0; i < pos; i++)
            {
                if (act.sig == null) 
                {
                    return false;
                }
                
                act = act.sig;
            }
            
            act.valor = NewVal;
            return true;
        }
    }
    public boolean delete(int pos)
    {
        if (inicio == null)
            return false;
        
        if (pos < 0)
        {
           return false; 
        }
        else if (pos > 0)
        {
            nodo act = inicio;
            
            for (int i = 0; i < pos - 1 ; i++)
            {
                if (act.sig == null) 
                {
                    return false;
                }
                
                act = act.sig;
            }
            
            act.sig = act.sig.sig;
            
            return true;
        }
        else
        {
            inicio = inicio.sig;
            return true;
        }
    }  
}
