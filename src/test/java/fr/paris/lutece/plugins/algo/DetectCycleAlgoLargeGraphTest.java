/*
 * Copyright (c) 2002-2020, City of Paris
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions
 * are met:
 *
 *  1. Redistributions of source code must retain the above copyright notice
 *     and the following disclaimer.
 *
 *  2. Redistributions in binary form must reproduce the above copyright notice
 *     and the following disclaimer in the documentation and/or other materials
 *     provided with the distribution.
 *
 *  3. Neither the name of 'Mairie de Paris' nor 'Lutece' nor the names of its
 *     contributors may be used to endorse or promote products derived from
 *     this software without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT HOLDERS OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 *
 * License 1.0
 */
package fr.paris.lutece.plugins.algo;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.Test;

import fr.paris.lutece.plugins.utils.algo.helper.DetectCycleGraphBuilder;

/**
 * Cycle detection on a graph with many paths (form of 40 steps, each step going to the next two): each node is explored once
 */
public class DetectCycleAlgoLargeGraphTest
{
    private static final int NB_NODES = 40;

    private static DetectCycleGraphBuilder chainWithSkips( )
    {
        DetectCycleGraphBuilder builder = DetectCycleGraphBuilder.builder( );
        for ( int i = 1; i < NB_NODES; i++ )
        {
            builder.addToGraph( i, i + 1 );
            if ( i + 2 <= NB_NODES )
            {
                builder.addToGraph( i, i + 2 );
            }
        }
        return builder;
    }

    @Test
    public void testAcyclicGraphWithManyPaths( )
    {
        assertTimeoutPreemptively( Duration.ofSeconds( 5 ), ( ) -> assertFalse( chainWithSkips( ).build( ).hasCycle( ) ) );
    }

    @Test
    public void testCycleAtTheEndOfAGraphWithManyPaths( )
    {
        assertTimeoutPreemptively( Duration.ofSeconds( 5 ), ( ) -> assertTrue( chainWithSkips( ).addToGraph( NB_NODES, 1 ).build( ).hasCycle( ) ) );
    }
}
