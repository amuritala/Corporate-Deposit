
package com.techstack.corebanking.stub;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Java class for FeeType2.
 * 
 * <p>The following schema fragment specifies the expected content contained within this class.
 * <pre>{@code
 * <simpleType name="FeeType2">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="I"/>
 *     <enumeration value="E"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "FeeType2")
@XmlEnum
public enum FeeType2 {

    I,
    E;

    public String value() {
        return name();
    }

    public static FeeType2 fromValue(String v) {
        return valueOf(v);
    }

}
