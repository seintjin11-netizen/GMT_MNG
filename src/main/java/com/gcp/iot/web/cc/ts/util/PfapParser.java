package com.gcp.iot.web.cc.ts.util;

import com.gcp.iot.web.cc.ts.*;

import javax.xml.stream.XMLEventReader;
import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.events.XMLEvent;
import java.io.InputStream;

public class PfapParser {
    private static final String CAP_NS = "urn:oasis:names:tc:emergency:cap:1.2";

    public static Object parse(InputStream is) throws Exception {
        XMLInputFactory f = XMLInputFactory.newFactory();
        f.setProperty(XMLInputFactory.IS_NAMESPACE_AWARE, false);
        XMLEventReader r = f.createXMLEventReader(is, "UTF-8");

        String cur = null, root = null, inner = null, propertyName = null, propertyValue = null;

        ConnectionRequest connReq = null;
        KeepAlivePayload keepAlive = null;
        KeepAliveMessage keepAliveAck = null;
        ReportTransmission reportTx = null;
        ConfigurationReport confRep = null;
        ConfigurationResponse confRes = null;

        boolean inValue = false; // ReportTransmission.Value
        boolean inProperty = false; // ConfigurationReport.Property
        while (r.hasNext()) {
            XMLEvent e = r.nextEvent();

            if (e.isStartElement()) {
                String name = e.asStartElement().getName().getLocalPart();
                if (root == null && "PFAP".equals(name)) {
                    root = "PFAP"; continue;
                }
                if ("ConnectionRequest".equals(name)) {
                    inner="ConnectionRequest";
                    connReq = new ConnectionRequest();
                } else if ("KeepAliveAck".equals(name)) {
                    inner="KeepAliveAck";
                    keepAliveAck = new KeepAliveMessage();
                } else if ("ReportTransmission".equals(name)) {
                    inner="ReportTransmission";
                    reportTx = new ReportTransmission();
                } else if ("ConfigurationResponse".equals(name)) {
                    inner="ConfigurationResponse";
                    confRes = new ConfigurationResponse();
                } else if ("ConfigurationReport".equals(name)) {
                    inner="ConfigurationReport";
                    confRep = new ConfigurationReport();
                } else if ("Value".equals(name) && "ReportTransmission".equals(inner)) {
                    inValue = true;
                } else if ("Property".equals(name) && "ConfigurationReport".equals(inner)) {
                    inProperty = true;
                    propertyName = null;
                    propertyValue = null;
                } else {
                    cur = name;
                }
            } else if (e.isCharacters()) {
                String text = e.asCharacters().getData();
                if (text.trim().isEmpty() || cur == null) continue;

                if ("ConnectionRequest".equals(inner) && connReq != null) {
                    switch (cur) {
                        case "MessageID":
                            connReq.setMessageId(text);
                            break;
                        case "SenderID":
                            connReq.setSenderId(text);
                            break;
                        case "ReceiverID":
                            connReq.setReceiverId(text);
                            break;
                        case "ID":
                            connReq.setId(text);
                            break;
                        case "Password":
                            connReq.setPassword(text);
                            break;
                        case "SentTime":
                            connReq.setSentTime(text);
                            break;
                    }
                }  else if ("KeepAliveAck".equals(inner) && keepAliveAck != null) {
                    switch (cur) {
                        case "MessageID":
                            keepAliveAck.setMessageId(text);
                            break;
                        case "SenderID":
                            keepAliveAck.setSenderId(text);
                            break;
                        case "ReceiverID":
                            keepAliveAck.setReceiverId(text);
                            break;
                        case "SentTime":
                            keepAliveAck.setSentTime(text);
                            break;
                    }
                } else if ("ReportTransmission".equals(inner) && reportTx != null) {
                    switch (cur) {
                        case "MessageID":
                            reportTx.setMessageId(text);
                            break;
                        case "SenderID":
                            reportTx.setSenderId(text);
                            break;
                        case "ReceiverID":
                            reportTx.setReceiverId(text);
                            break;
                        case "SentTime":
                            reportTx.setSentTime(text);
                            break;
                        case "Type":
                            reportTx.setType(text);
                            break;
                        case "AlertID":
                            if (inValue) {
                                reportTx.setAlertId(text);
                            }
                            break;
                        case "AlertResult":
                            if (inValue) {
                                reportTx.setAlertResult(text);
                            }
                            break;
                    }
                } else if ("ConfigurationResponse".equals(inner) && confRes != null) {
                    switch (cur) {
                        case "MessageId":
                            confRes.setMessageId(text);
                            break;
                        case "SenderID":
                            confRes.setSenderId(text);
                            break;
                        case "ReceiverID":
                            confRes.setReceiverId(text);
                            break;
                        case "SentTime":
                            confRes.setSentTime(text);
                            break;
                        case "Result":
                            confRes.setResult(text);
                            break;
                        case "ResultDescription":
                            confRes.setResultDescription(text);
                            break;
                    }
                } else if ("ConfigurationReport".equals(inner) && confRep != null) {
                    switch (cur) {
                        case "MessageId":
                            confRep.setMessageId(text);
                            break;
                        case "SenderID":
                            confRep.setSenderId(text);
                            break;
                        case "ReceiverID":
                            confRep.setReceiverId(text);
                            break;
                        case "SentTime":
                            confRep.setSentTime(text);
                            break;
                    }
                    if (inProperty) {
                        if (propertyName == null) {
                            propertyName = text;
                        } else {
                            propertyValue = text;
                            confRep.getProperty().add(new ConfigurationReportProperty(propertyName, propertyValue));
                            inProperty = false;
                        }
                    }
                }
            } else if (e.isEndElement()) {
                String name = e.asEndElement().getName().getLocalPart();
                if ("Value".equals(name)) inValue = false;
                if (name.equals(inner)) {
                    if (connReq != null && "ConnectionRequest".equals(name)) return connReq;
                    if (keepAlive != null && "KeepAlive".equals(name)) return keepAlive;
                    if (keepAliveAck != null && "KeepAliveAck".equals(name)) return keepAliveAck;
                    if (reportTx != null && "ReportTransmission".equals(name)) return reportTx;
                    if (confRes != null && "ConfigurationResponse".equals(name)) return confRes;
                    if (confRep != null && "ConfigurationReport".equals(name)) return confRep;
                }
                cur = null;
            }
        }
        return null;
    }
}
