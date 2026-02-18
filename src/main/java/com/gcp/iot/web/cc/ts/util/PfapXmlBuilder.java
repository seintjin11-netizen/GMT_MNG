package com.gcp.iot.web.cc.ts.util;

import com.gcp.iot.web.cc.ts.*;

import javax.xml.stream.XMLOutputFactory;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamWriter;
import java.io.StringWriter;
import java.util.Arrays;

public class PfapXmlBuilder {
    private static final String CAP_NS = "urn:oasis:names:tc:emergency:cap:1.2";
    private static final String CAP_PREFIX = "cap";

    public static String buildAlertTransmission(AlertPayload p) throws Exception {
        XMLOutputFactory f = XMLOutputFactory.newFactory();
        StringWriter sw = new StringWriter();
        XMLStreamWriter w = f.createXMLStreamWriter(sw);

        w.writeCharacters("\n");
        w.writeStartElement("PFAP");

        // <AlertTransmission>
        w.writeCharacters("\n  ");
        w.writeStartElement("AlertTransmission");

        writeSimple(w, "MessageID", p.getMessageId(), 4);
        writeSimple(w, "SenderID", p.getSenderId(), 4);
        writeSimple(w, "ReceiverID", p.getReceiverId(), 4);
        writeSimple(w, "SentTime", p.getSentTime(), 4);


        // <Data>
        w.writeCharacters("\n    ");
        w.writeStartElement("Data");

        // <cap:alert xmlns:cap="...">
        w.writeCharacters("\n      ");
        w.setPrefix(CAP_PREFIX, CAP_NS);
        w.writeStartElement(CAP_PREFIX, "alert", CAP_NS);
        w.writeNamespace(CAP_PREFIX, CAP_NS);

        // --- cap alert core fields ---
        writeCap(w, "identifier", p.getIdentifier(), 8);
        writeCap(w, "sender", p.getSender(), 8);
        writeCap(w, "sent", p.getSentIso(), 8);
        writeCap(w, "status", p.getStatus(), 8);
        writeCap(w, "msgType", p.getMsgType(), 8);
        writeCap(w, "source", p.getSource(), 8);
        writeCap(w, "scope", p.getScope(), 8);
        writeCap(w, "addresses", p.getAddresses(), 8);
        writeCap(w, "code", p.getCode(), 8);
        writeCap(w, "note", p.getNote(), 8);
        writeCap(w, "language", p.getLanguage(), 8);
        writeCap(w, "references", p.getReferences(), 8);

        // <cap:info>
        w.writeCharacters("\n        ");
        w.writeStartElement(CAP_PREFIX, "info", CAP_NS);
        writeCap(w, "category", p.getCategory(), 10);
        writeCap(w, "event", p.getEvent(), 10);
        writeCap(w, "urgency", p.getUrgency(), 10);
        writeCap(w, "severity", p.getSeverity(), 10);
        writeCap(w, "certainty", p.getCertainty(), 10);

        // eventCode 복수
        for (CapEventCode ec : p.getEventCodes()) {
            w.writeCharacters("\n          ");
            w.writeStartElement(CAP_PREFIX, "eventCode", CAP_NS);
            writeCap(w, "valueName", ec.getValueName(), 12);
            writeCap(w, "value", ec.getValue(), 12);
            w.writeCharacters("\n          ");
            w.writeEndElement(); // eventCode
        }

        writeCap(w, "senderName", p.getSenderName(), 10);
        writeCap(w, "headline", p.getHeadline(), 10);

        // parameter 복수
        for (CapParameter param : p.getParameters()) {
            w.writeCharacters("\n          ");
            w.writeStartElement(CAP_PREFIX, "parameter", CAP_NS);
            writeCap(w, "valueName", param.getValueName(), 12);
            writeCap(w, "value", param.getValue(), 12);
            w.writeCharacters("\n          ");
            w.writeEndElement(); // parameter
        }

        w.writeCharacters("\n        ");
        w.writeEndElement(); // cap:info

        w.writeCharacters("\n      ");
        w.writeEndElement(); // cap:alert
        // </Data>
        w.writeCharacters("\n    ");
        w.writeEndElement(); // Data

        w.writeCharacters("\n  ");
        w.writeEndElement(); // AlertTransmission

        w.writeCharacters("\n");
        w.writeEndElement(); // PFAP
        w.writeEndDocument();
        w.flush();
        return sw.toString();
    }

    public static String buildConnectionResponse(ConnectionResponse r) {
        return new StringBuilder()
                .append("<PFAP>")
                .append("<ConnectionResponse>")
                .append(tag("MessageID", r.getMessageId()))
                .append(tag("SenderID", r.getSenderId()))
                .append(tag("ReceiverID", r.getReceiverId()))
                .append(tag("SentTime", r.getSentTime()))
                .append(tag("Result", r.getResult()))
                .append("</ConnectionResponse>")
                .append("</PFAP>")
                .toString();
    }

    public static String buildKeepAliveMessage(KeepAlivePayload ka) {
        return new StringBuilder()
                .append("<PFAP>")
                .append("<KeepAlive>")
                .append(tag("MessageID", ka.getMessageId()))
                .append(tag("SenderID", ka.getSenderId()))
                .append(tag("ReceiverID", ka.getReceiverId()))
                .append(tag("SentTime", ka.getSentTime()))
                .append("</KeepAlive>")
                .append("</PFAP>")
                .toString();
    }

    public static String buildReportResponse(ReportResponse r) {
        return new StringBuilder()
                .append("<PFAP>")
                .append("<ReportResponse>")
                .append(tag("MessageID", r.getMessageId()))
                .append(tag("SenderID", r.getSenderId()))
                .append(tag("ReceiverID", r.getReceiverId()))
                .append(tag("SentTime", r.getSentTime()))
                .append(tag("Result", r.getResult()))
                .append(tag("ResultDescription", r.getResultDescription()))
                .append("</ReportResponse>")
                .append("</PFAP>")
                .toString();
    }

    public static String buildConfigurationRequest(ConfigurationRequest cr) {
        StringBuilder sb = new StringBuilder();
        sb.append("<PFAP>")
          .append("<ConfigurationRequest>")
          .append(tag("MessageID", cr.getMessageId()))
          .append(tag("SenderID", cr.getSenderId()))
          .append(tag("ReceiverID", cr.getReceiverId()))
          .append(tag("SentTime", cr.getSentTime()))
          .append("<Property>");
        for (ConfigurationReportProperty crp : cr.getProperty()) {
            sb.append("<Name>")
                    .append(crp.getName())
                    .append("</Name>")
                    .append("<Value>")
                    .append(crp.getValue())
                    .append("</Value>");
        }
//          .append(tag("Name", cr.getName1()))
//          .append(tag("Value", cr.getValue1()));
//        if (EgovStringUtil.isNotEmpty(cr.getName2()) && EgovStringUtil.isNotEmpty(cr.getValue2())) {
//            sb.append(tag("Name", cr.getName2()))
//              .append(tag("Value", cr.getValue2()));
//        }
//        if (EgovStringUtil.isNotEmpty(cr.getName3()) && EgovStringUtil.isNotEmpty(cr.getValue3())) {
//            sb.append(tag("Name", cr.getName3()))
//              .append(tag("Value", cr.getValue3()));
//        }
        sb.append("</Property>")
          .append("</ConfigurationRequest>")
          .append("</PFAP>");
        return sb.toString();
    }

    public static String buildConfigurationReportResponse(ConfigurationReportResponse crr) {
        StringBuilder sb = new StringBuilder();
        sb.append("<PFAP>")
          .append("<ConfigurationReportResponse>")
          .append(tag("MessageID", crr.getMessageId()))
          .append(tag("SenderID", crr.getSenderId()))
          .append(tag("ReceiverID", crr.getReceiverId()))
          .append(tag("SentTime", crr.getSentTime()))
          .append(tag("Result", crr.getResult()))
          .append(tag("ResultDescription", crr.getResultDescription()))
          .append("</ConfigurationReportResponse>")
          .append("</PFAP>");
        return sb.toString();
    }

    // Helpers
    private static String tag(String n, String v) {
        if (v == null) v = "";
        return "<" + n + ">" + v + "</" + n + ">";
    }

    private static void writeSimple(XMLStreamWriter w, String name, String value, int indent) throws XMLStreamException {
        w.writeCharacters("\n");
        w.writeCharacters(spaces(indent));
        w.writeStartElement(name);
        if (value != null) w.writeCharacters(value);
        w.writeEndElement();
    }

    private static void writeCap(XMLStreamWriter w, String localName, String value, int indent) throws XMLStreamException {
        w.writeCharacters("\n");
        w.writeCharacters(spaces(indent));
        w.writeStartElement(CAP_PREFIX, localName, CAP_NS);
        if (value != null) w.writeCharacters(value);
        w.writeEndElement();
    }

    private static String spaces(int n) {
        if (n <= 0) return "";
        char[] chars = new char[n];
        Arrays.fill(chars, ' ');
        return new String(chars);
    }
}
