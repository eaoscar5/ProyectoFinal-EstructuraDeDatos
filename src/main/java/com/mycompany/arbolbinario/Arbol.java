/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arbolbinario;

/**
 *
 * @author Shiny
 */
public class Arbol 
{
    public nodo raiz;
    public nodo obs;
    
    public Arbol ()
    {
        raiz = null;
        obs = null;
    }
    
    public void Recorrido()
    {
        RecorridoRec(raiz);
    }
    public void RecorridoRec (nodo act)
    {
        if (act != null)
        {
            System.out.print(act.valor + ", ");
            RecorridoRec(act.izq);
            
            System.out.print(act.valor + ", ");
            RecorridoRec(act.der);
            
            System.out.print(act.valor + ", ");
        }
    }
    
    public boolean FindKey(int v)
    {
        boolean found  = false;
        nodo q;
        q = raiz;
        
        while (!found && q != null)
        {
            if (v == q.valor)
            {
                obs = q;
                found = true;
            }
            else 
            {
                if (v < q.valor)
                {
                    if (q.izq == null)
                        obs = q;
                    q = q.izq;
                }
                else 
                {
                    if (q.der == null) 
                        obs = q;
                    q = q.der;
                }
            }
        }
        return found;
    }

    public void Insert (int v)
    {
        nodo nuevo, psave;
        boolean found = false;
        psave = obs;
        found = FindKey(v);
        
        if (found)
        {
            System.out.println("El nodo ya existe.");
            obs = psave;
        }
        else
        {
            nuevo = new nodo(v);
            
            if (raiz == null)
            {
                raiz = nuevo;
            }
            else 
            {
                if (v < obs.valor)
                    obs.izq = nuevo;
                else
                    obs.der = nuevo;
            }
            
            obs = nuevo;
        } 
    }
    
    public int Altura()
    {
        return AlturaRecorrido(raiz);
    }
            
    public int AlturaRecorrido(nodo act)
    {
        if (act == null)
            return 0;
        
        int hijoLeft = AlturaRecorrido(act.izq);
        int hijoRight = AlturaRecorrido(act.der);
       
        if(hijoLeft > hijoRight || hijoLeft == hijoRight)
            return hijoLeft + 1;
        else
            return hijoRight + 1;
    }
    
    public int Tamano()
    {
        return TamRecorrido(raiz);
    }
    
    public int TamRecorrido(nodo act)
    {
        if (act == null)
            return 0;
        
        int hijoLeft = TamRecorrido(act.izq);
        int hijoRight = TamRecorrido(act.der);
        
        return ( hijoLeft + hijoRight ) + 1;
    }
    
    public double LRP()
    {
        int n =  0;
        double promedio = LRPRecorrido(raiz, n)/ TamRecorrido(raiz);
        
        return promedio;
    }
    public double LRPRecorrido(nodo act, int n)
    {
        
        if (act != null)
        {
            
            double hijoL = LRPRecorrido(act.izq, n+1);
            double hijoR = LRPRecorrido(act.der, n+1);
            
            double suma = (hijoL + hijoR) + n + 1;
            
            return suma;
            
        }
        return 0;
    }
}
