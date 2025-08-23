package rn3;

import android.util.Base64;
import android.util.JsonReader;
import androidx.annotation.NonNull;
import bo3.C6798d;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.io.IOException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import qn3.AbstractC62696f0;
import qn3.C62685a;
import zn3.InterfaceC88075a;

/* compiled from: CrashlyticsReportJsonTransform.java */
/* renamed from: rn3.j */
/* loaded from: classes10.dex */
public class C65744j {

    /* renamed from: a */
    public static final InterfaceC88075a f263862a = new C6798d().m29337j(C62685a.f249630a).m29338k(true).m29336i();

    /* compiled from: CrashlyticsReportJsonTransform.java */
    /* renamed from: rn3.j$a */
    public interface a<T> {
        /* renamed from: a */
        T mo206041a(@NonNull JsonReader jsonReader) throws IOException;
    }

    @NonNull
    /* renamed from: A */
    public static AbstractC62696f0.e.d.f m206042A(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.f.a aVarM195394a = AbstractC62696f0.e.d.f.m195394a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("assignments")) {
                aVarM195394a.mo195397b(m206064n(jsonReader, new a() { // from class: rn3.f
                    @Override // rn3.C65744j.a
                    /* renamed from: a */
                    public final Object mo206041a(JsonReader jsonReader2) {
                        return C65744j.m206076z(jsonReader2);
                    }
                }));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM195394a.mo195396a();
    }

    @NonNull
    /* renamed from: B */
    public static AbstractC62696f0.e.d.a.b.AbstractC90075d m206043B(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.a.b.AbstractC90075d.AbstractC90076a abstractC90076aM195315a = AbstractC62696f0.e.d.a.b.AbstractC90075d.m195315a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "address":
                    abstractC90076aM195315a.mo195320b(jsonReader.nextLong());
                    break;
                case "code":
                    abstractC90076aM195315a.mo195321c(jsonReader.nextString());
                    break;
                case "name":
                    abstractC90076aM195315a.mo195322d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90076aM195315a.mo195319a();
    }

    @NonNull
    /* renamed from: C */
    public static AbstractC62696f0.e.d.a.b.AbstractC90077e m206044C(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90078a abstractC90078aM195323a = AbstractC62696f0.e.d.a.b.AbstractC90077e.m195323a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC90078aM195323a.mo195328b(m206064n(jsonReader, new C65743i()));
                    break;
                case "name":
                    abstractC90078aM195323a.mo195330d(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC90078aM195323a.mo195329c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90078aM195323a.mo195327a();
    }

    @NonNull
    /* renamed from: D */
    public static AbstractC62696f0.d.b m206045D(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.d.b.a aVarM195180a = AbstractC62696f0.d.b.m195180a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("filename")) {
                aVarM195180a.mo195185c(jsonReader.nextString());
            } else if (strNextName.equals("contents")) {
                aVarM195180a.mo195184b(Base64.decode(jsonReader.nextString(), 2));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM195180a.mo195183a();
    }

    @NonNull
    /* renamed from: E */
    public static AbstractC62696f0.d m206046E(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.d.a aVarM195179a = AbstractC62696f0.d.m195179a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("files")) {
                aVarM195179a.mo195165b(m206064n(jsonReader, new a() { // from class: rn3.e
                    @Override // rn3.C65744j.a
                    /* renamed from: a */
                    public final Object mo206041a(JsonReader jsonReader2) {
                        return C65744j.m206045D(jsonReader2);
                    }
                }));
            } else if (strNextName.equals("orgId")) {
                aVarM195179a.mo195166c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM195179a.mo195164a();
    }

    @NonNull
    /* renamed from: F */
    public static AbstractC62696f0.e.AbstractC90084e m206047F(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.AbstractC90084e.a aVarM195398a = AbstractC62696f0.e.AbstractC90084e.m195398a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildVersion":
                    aVarM195398a.mo195404b(jsonReader.nextString());
                    break;
                case "jailbroken":
                    aVarM195398a.mo195405c(jsonReader.nextBoolean());
                    break;
                case "version":
                    aVarM195398a.mo195407e(jsonReader.nextString());
                    break;
                case "platform":
                    aVarM195398a.mo195406d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarM195398a.mo195403a();
    }

    @NonNull
    /* renamed from: G */
    public static AbstractC62696f0.e.d.a.c m206048G(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.a.c.AbstractC90081a abstractC90081aM195343a = AbstractC62696f0.e.d.a.c.m195343a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "pid":
                    abstractC90081aM195343a.mo195351d(jsonReader.nextInt());
                    break;
                case "processName":
                    abstractC90081aM195343a.mo195352e(jsonReader.nextString());
                    break;
                case "defaultProcess":
                    abstractC90081aM195343a.mo195349b(jsonReader.nextBoolean());
                    break;
                case "importance":
                    abstractC90081aM195343a.mo195350c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90081aM195343a.mo195348a();
    }

    @NonNull
    /* renamed from: H */
    public static AbstractC62696f0 m206049H(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.b bVarM195168b = AbstractC62696f0.m195168b();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "ndkPayload":
                    bVarM195168b.mo195106j(m206046E(jsonReader));
                    break;
                case "sdkVersion":
                    bVarM195168b.mo195108l(jsonReader.nextString());
                    break;
                case "appQualitySessionId":
                    bVarM195168b.mo195099c(jsonReader.nextString());
                    break;
                case "appExitInfo":
                    bVarM195168b.mo195098b(m206063m(jsonReader));
                    break;
                case "buildVersion":
                    bVarM195168b.mo195100d(jsonReader.nextString());
                    break;
                case "firebaseAuthenticationToken":
                    bVarM195168b.mo195102f(jsonReader.nextString());
                    break;
                case "gmpAppId":
                    bVarM195168b.mo195104h(jsonReader.nextString());
                    break;
                case "installationUuid":
                    bVarM195168b.mo195105i(jsonReader.nextString());
                    break;
                case "firebaseInstallationId":
                    bVarM195168b.mo195103g(jsonReader.nextString());
                    break;
                case "platform":
                    bVarM195168b.mo195107k(jsonReader.nextInt());
                    break;
                case "displayVersion":
                    bVarM195168b.mo195101e(jsonReader.nextString());
                    break;
                case "session":
                    bVarM195168b.mo195109m(m206051J(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarM195168b.mo195097a();
    }

    @NonNull
    /* renamed from: I */
    public static AbstractC62696f0.e.d.AbstractC90083e.b m206050I(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.AbstractC90083e.b.a aVarM195388a = AbstractC62696f0.e.d.AbstractC90083e.b.m195388a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals("variantId")) {
                aVarM195388a.mo195393c(jsonReader.nextString());
            } else if (strNextName.equals("rolloutId")) {
                aVarM195388a.mo195392b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM195388a.mo195391a();
    }

    @NonNull
    /* renamed from: J */
    public static AbstractC62696f0.e m206051J(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.b bVarM195186a = AbstractC62696f0.e.m195186a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "startedAt":
                    bVarM195186a.mo195232m(jsonReader.nextLong());
                    break;
                case "appQualitySessionId":
                    bVarM195186a.mo195222c(jsonReader.nextString());
                    break;
                case "identifier":
                    bVarM195186a.m195230k(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "endedAt":
                    bVarM195186a.mo195225f(Long.valueOf(jsonReader.nextLong()));
                    break;
                case "device":
                    bVarM195186a.mo195224e(m206067q(jsonReader));
                    break;
                case "events":
                    bVarM195186a.mo195226g(m206064n(jsonReader, new a() { // from class: rn3.d
                        @Override // rn3.C65744j.a
                        /* renamed from: a */
                        public final Object mo206041a(JsonReader jsonReader2) {
                            return C65744j.m206068r(jsonReader2);
                        }
                    }));
                    break;
                case "os":
                    bVarM195186a.mo195231l(m206047F(jsonReader));
                    break;
                case "app":
                    bVarM195186a.mo195221b(m206062l(jsonReader));
                    break;
                case "user":
                    bVarM195186a.mo195233n(m206052K(jsonReader));
                    break;
                case "generator":
                    bVarM195186a.mo195227h(jsonReader.nextString());
                    break;
                case "crashed":
                    bVarM195186a.mo195223d(jsonReader.nextBoolean());
                    break;
                case "generatorType":
                    bVarM195186a.mo195228i(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarM195186a.mo195220a();
    }

    @NonNull
    /* renamed from: K */
    public static AbstractC62696f0.e.f m206052K(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.f.a aVarM195408a = AbstractC62696f0.e.f.m195408a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals(ConditionArgument.JSON_PROPERTY_IDENTIFIER)) {
                aVarM195408a.mo195083b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM195408a.mo195082a();
    }

    @NonNull
    /* renamed from: l */
    public static AbstractC62696f0.e.a m206062l(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.a.AbstractC90069a abstractC90069aM195204a = AbstractC62696f0.e.a.m195204a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "identifier":
                    abstractC90069aM195204a.mo195216e(jsonReader.nextString());
                    break;
                case "developmentPlatform":
                    abstractC90069aM195204a.mo195213b(jsonReader.nextString());
                    break;
                case "developmentPlatformVersion":
                    abstractC90069aM195204a.mo195214c(jsonReader.nextString());
                    break;
                case "version":
                    abstractC90069aM195204a.mo195218g(jsonReader.nextString());
                    break;
                case "installationUuid":
                    abstractC90069aM195204a.mo195217f(jsonReader.nextString());
                    break;
                case "displayVersion":
                    abstractC90069aM195204a.mo195215d(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90069aM195204a.mo195212a();
    }

    @NonNull
    /* renamed from: m */
    public static AbstractC62696f0.a m206063m(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.a.b bVarM195176a = AbstractC62696f0.a.m195176a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "buildIdMappingForArch":
                    bVarM195176a.mo195123b(m206064n(jsonReader, new a() { // from class: rn3.a
                        @Override // rn3.C65744j.a
                        /* renamed from: a */
                        public final Object mo206041a(JsonReader jsonReader2) {
                            return C65744j.m206065o(jsonReader2);
                        }
                    }));
                    break;
                case "pid":
                    bVarM195176a.mo195125d(jsonReader.nextInt());
                    break;
                case "pss":
                    bVarM195176a.mo195127f(jsonReader.nextLong());
                    break;
                case "rss":
                    bVarM195176a.mo195129h(jsonReader.nextLong());
                    break;
                case "timestamp":
                    bVarM195176a.mo195130i(jsonReader.nextLong());
                    break;
                case "processName":
                    bVarM195176a.mo195126e(jsonReader.nextString());
                    break;
                case "reasonCode":
                    bVarM195176a.mo195128g(jsonReader.nextInt());
                    break;
                case "traceFile":
                    bVarM195176a.mo195131j(jsonReader.nextString());
                    break;
                case "importance":
                    bVarM195176a.mo195124c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarM195176a.mo195122a();
    }

    @NonNull
    /* renamed from: n */
    public static <T> List<T> m206064n(@NonNull JsonReader jsonReader, @NonNull a<T> aVar) throws IOException {
        ArrayList arrayList = new ArrayList();
        jsonReader.beginArray();
        while (jsonReader.hasNext()) {
            arrayList.add(aVar.mo206041a(jsonReader));
        }
        jsonReader.endArray();
        return Collections.unmodifiableList(arrayList);
    }

    @NonNull
    /* renamed from: o */
    public static AbstractC62696f0.a.AbstractC90067a m206065o(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.a.AbstractC90067a.AbstractC90068a abstractC90068aM195177a = AbstractC62696f0.a.AbstractC90067a.m195177a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "libraryName":
                    abstractC90068aM195177a.mo195144d(jsonReader.nextString());
                    break;
                case "arch":
                    abstractC90068aM195177a.mo195142b(jsonReader.nextString());
                    break;
                case "buildId":
                    abstractC90068aM195177a.mo195143c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90068aM195177a.mo195141a();
    }

    @NonNull
    /* renamed from: p */
    public static AbstractC62696f0.c m206066p(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.c.a aVarM195178a = AbstractC62696f0.c.m195178a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            if (strNextName.equals(Element.JSON_PROPERTY_KEY)) {
                aVarM195178a.mo195157b(jsonReader.nextString());
            } else if (strNextName.equals("value")) {
                aVarM195178a.mo195158c(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM195178a.mo195156a();
    }

    @NonNull
    /* renamed from: q */
    public static AbstractC62696f0.e.c m206067q(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.c.a aVarM195234a = AbstractC62696f0.e.c.m195234a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "simulator":
                    aVarM195234a.mo195252i(jsonReader.nextBoolean());
                    break;
                case "manufacturer":
                    aVarM195234a.mo195248e(jsonReader.nextString());
                    break;
                case "ram":
                    aVarM195234a.mo195251h(jsonReader.nextLong());
                    break;
                case "arch":
                    aVarM195234a.mo195245b(jsonReader.nextInt());
                    break;
                case "diskSpace":
                    aVarM195234a.mo195247d(jsonReader.nextLong());
                    break;
                case "cores":
                    aVarM195234a.mo195246c(jsonReader.nextInt());
                    break;
                case "model":
                    aVarM195234a.mo195249f(jsonReader.nextString());
                    break;
                case "state":
                    aVarM195234a.mo195253j(jsonReader.nextInt());
                    break;
                case "modelClass":
                    aVarM195234a.mo195250g(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarM195234a.mo195244a();
    }

    @NonNull
    /* renamed from: r */
    public static AbstractC62696f0.e.d m206068r(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.b bVarM195254a = AbstractC62696f0.e.d.m195254a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "device":
                    bVarM195254a.mo195355c(m206071u(jsonReader));
                    break;
                case "rollouts":
                    bVarM195254a.mo195357e(m206042A(jsonReader));
                    break;
                case "app":
                    bVarM195254a.mo195354b(m206069s(jsonReader));
                    break;
                case "log":
                    bVarM195254a.mo195356d(m206075y(jsonReader));
                    break;
                case "type":
                    bVarM195254a.mo195359g(jsonReader.nextString());
                    break;
                case "timestamp":
                    bVarM195254a.mo195358f(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return bVarM195254a.mo195353a();
    }

    @NonNull
    /* renamed from: s */
    public static AbstractC62696f0.e.d.a m206069s(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.a.AbstractC90070a abstractC90070aM195262a = AbstractC62696f0.e.d.a.m195262a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appProcessDetails":
                    abstractC90070aM195262a.mo195272b(m206064n(jsonReader, new a() { // from class: rn3.c
                        @Override // rn3.C65744j.a
                        /* renamed from: a */
                        public final Object mo206041a(JsonReader jsonReader2) {
                            return C65744j.m206048G(jsonReader2);
                        }
                    }));
                    break;
                case "background":
                    abstractC90070aM195262a.mo195273c(Boolean.valueOf(jsonReader.nextBoolean()));
                    break;
                case "execution":
                    abstractC90070aM195262a.mo195276f(m206072v(jsonReader));
                    break;
                case "internalKeys":
                    abstractC90070aM195262a.mo195277g(m206064n(jsonReader, new a() { // from class: rn3.b
                        @Override // rn3.C65744j.a
                        /* renamed from: a */
                        public final Object mo206041a(JsonReader jsonReader2) {
                            return C65744j.m206066p(jsonReader2);
                        }
                    }));
                    break;
                case "customAttributes":
                    abstractC90070aM195262a.mo195275e(m206064n(jsonReader, new a() { // from class: rn3.b
                        @Override // rn3.C65744j.a
                        /* renamed from: a */
                        public final Object mo206041a(JsonReader jsonReader2) {
                            return C65744j.m206066p(jsonReader2);
                        }
                    }));
                    break;
                case "uiOrientation":
                    abstractC90070aM195262a.mo195278h(jsonReader.nextInt());
                    break;
                case "currentProcessDetails":
                    abstractC90070aM195262a.mo195274d(m206048G(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90070aM195262a.mo195271a();
    }

    @NonNull
    /* renamed from: t */
    public static AbstractC62696f0.e.d.a.b.AbstractC90071a m206070t(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.a.b.AbstractC90071a.AbstractC90072a abstractC90072aM195285a = AbstractC62696f0.e.d.a.b.AbstractC90071a.m195285a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "name":
                    abstractC90072aM195285a.mo195293c(jsonReader.nextString());
                    break;
                case "size":
                    abstractC90072aM195285a.mo195294d(jsonReader.nextLong());
                    break;
                case "uuid":
                    abstractC90072aM195285a.m195296f(Base64.decode(jsonReader.nextString(), 2));
                    break;
                case "baseAddress":
                    abstractC90072aM195285a.mo195292b(jsonReader.nextLong());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90072aM195285a.mo195291a();
    }

    @NonNull
    /* renamed from: u */
    public static AbstractC62696f0.e.d.c m206071u(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.c.a aVarM195360a = AbstractC62696f0.e.d.c.m195360a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "batteryLevel":
                    aVarM195360a.mo195368b(Double.valueOf(jsonReader.nextDouble()));
                    break;
                case "batteryVelocity":
                    aVarM195360a.mo195369c(jsonReader.nextInt());
                    break;
                case "orientation":
                    aVarM195360a.mo195371e(jsonReader.nextInt());
                    break;
                case "diskUsed":
                    aVarM195360a.mo195370d(jsonReader.nextLong());
                    break;
                case "ramUsed":
                    aVarM195360a.mo195373g(jsonReader.nextLong());
                    break;
                case "proximityOn":
                    aVarM195360a.mo195372f(jsonReader.nextBoolean());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarM195360a.mo195367a();
    }

    @NonNull
    /* renamed from: v */
    public static AbstractC62696f0.e.d.a.b m206072v(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.a.b.AbstractC90073b abstractC90073bM195279a = AbstractC62696f0.e.d.a.b.m195279a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "appExitInfo":
                    abstractC90073bM195279a.mo195298b(m206063m(jsonReader));
                    break;
                case "threads":
                    abstractC90073bM195279a.mo195302f(m206064n(jsonReader, new a() { // from class: rn3.g
                        @Override // rn3.C65744j.a
                        /* renamed from: a */
                        public final Object mo206041a(JsonReader jsonReader2) {
                            return C65744j.m206044C(jsonReader2);
                        }
                    }));
                    break;
                case "signal":
                    abstractC90073bM195279a.mo195301e(m206043B(jsonReader));
                    break;
                case "binaries":
                    abstractC90073bM195279a.mo195299c(m206064n(jsonReader, new a() { // from class: rn3.h
                        @Override // rn3.C65744j.a
                        /* renamed from: a */
                        public final Object mo206041a(JsonReader jsonReader2) {
                            return C65744j.m206070t(jsonReader2);
                        }
                    }));
                    break;
                case "exception":
                    abstractC90073bM195279a.mo195300d(m206073w(jsonReader));
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90073bM195279a.mo195297a();
    }

    @NonNull
    /* renamed from: w */
    public static AbstractC62696f0.e.d.a.b.c m206073w(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.a.b.c.AbstractC90074a abstractC90074aM195303a = AbstractC62696f0.e.d.a.b.c.m195303a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "frames":
                    abstractC90074aM195303a.mo195311c(m206064n(jsonReader, new C65743i()));
                    break;
                case "reason":
                    abstractC90074aM195303a.mo195313e(jsonReader.nextString());
                    break;
                case "type":
                    abstractC90074aM195303a.mo195314f(jsonReader.nextString());
                    break;
                case "causedBy":
                    abstractC90074aM195303a.mo195310b(m206073w(jsonReader));
                    break;
                case "overflowCount":
                    abstractC90074aM195303a.mo195312d(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90074aM195303a.mo195309a();
    }

    @NonNull
    /* renamed from: x */
    public static AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b m206074x(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.AbstractC90080a abstractC90080aM195331a = AbstractC62696f0.e.d.a.b.AbstractC90077e.AbstractC90079b.m195331a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "offset":
                    abstractC90080aM195331a.mo195340d(jsonReader.nextLong());
                    break;
                case "symbol":
                    abstractC90080aM195331a.mo195342f(jsonReader.nextString());
                    break;
                case "pc":
                    abstractC90080aM195331a.mo195341e(jsonReader.nextLong());
                    break;
                case "file":
                    abstractC90080aM195331a.mo195338b(jsonReader.nextString());
                    break;
                case "importance":
                    abstractC90080aM195331a.mo195339c(jsonReader.nextInt());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return abstractC90080aM195331a.mo195337a();
    }

    @NonNull
    /* renamed from: y */
    public static AbstractC62696f0.e.d.AbstractC90082d m206075y(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.AbstractC90082d.a aVarM195374a = AbstractC62696f0.e.d.AbstractC90082d.m195374a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            if (jsonReader.nextName().equals("content")) {
                aVarM195374a.mo195377b(jsonReader.nextString());
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        return aVarM195374a.mo195376a();
    }

    @NonNull
    /* renamed from: z */
    public static AbstractC62696f0.e.d.AbstractC90083e m206076z(@NonNull JsonReader jsonReader) throws IOException {
        AbstractC62696f0.e.d.AbstractC90083e.a aVarM195378a = AbstractC62696f0.e.d.AbstractC90083e.m195378a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            strNextName.getClass();
            switch (strNextName) {
                case "parameterKey":
                    aVarM195378a.mo195384b(jsonReader.nextString());
                    break;
                case "templateVersion":
                    aVarM195378a.mo195387e(jsonReader.nextLong());
                    break;
                case "rolloutVariant":
                    aVarM195378a.mo195386d(m206050I(jsonReader));
                    break;
                case "parameterValue":
                    aVarM195378a.mo195385c(jsonReader.nextString());
                    break;
                default:
                    jsonReader.skipValue();
                    break;
            }
        }
        jsonReader.endObject();
        return aVarM195378a.mo195383a();
    }

    @NonNull
    /* renamed from: L */
    public AbstractC62696f0 m206077L(@NonNull String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                AbstractC62696f0 abstractC62696f0M206049H = m206049H(jsonReader);
                jsonReader.close();
                return abstractC62696f0M206049H;
            } finally {
            }
        } catch (IllegalStateException e14) {
            throw new IOException(e14);
        }
    }

    @NonNull
    /* renamed from: M */
    public String m206078M(@NonNull AbstractC62696f0 abstractC62696f0) {
        return f263862a.mo29342b(abstractC62696f0);
    }

    @NonNull
    /* renamed from: j */
    public AbstractC62696f0.e.d m206079j(@NonNull String str) throws IOException {
        try {
            JsonReader jsonReader = new JsonReader(new StringReader(str));
            try {
                AbstractC62696f0.e.d dVarM206068r = m206068r(jsonReader);
                jsonReader.close();
                return dVarM206068r;
            } finally {
            }
        } catch (IllegalStateException e14) {
            throw new IOException(e14);
        }
    }

    @NonNull
    /* renamed from: k */
    public String m206080k(@NonNull AbstractC62696f0.e.d dVar) {
        return f263862a.mo29342b(dVar);
    }
}
