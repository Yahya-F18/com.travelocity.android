package jm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.C40200m2;
import ke.C40242t2;
import ke.C40256w1;
import ke.C40262x2;
import ke.C40266y1;
import ke.GeoURI;
import ke.HttpURI;
import ke.MailToURI;
import ke.SelfReferencedURI;
import ke.TelURI;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationPreferencesURIImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljm/d0;", "Lma/a;", "Ljm/c0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljm/c0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljm/c0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jm.d0 */
/* loaded from: classes14.dex */
public final class C37127d0 implements InterfaceC46460a<CommunicationPreferencesURI> {

    /* renamed from: a */
    @NotNull
    public static final C37127d0 f142647a = new C37127d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "value");

    /* renamed from: c */
    public static final int f142649c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationPreferencesURI fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        HttpURI httpURIFromJson;
        GeoURI geoURIFromJson;
        MailToURI mailToURIFromJson;
        TelURI telURIFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        SelfReferencedURI selfReferencedURIFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 1) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("HttpURI"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            httpURIFromJson = C40266y1.f156645a.fromJson(reader, customScalarAdapters);
        } else {
            httpURIFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("GeoURI"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            geoURIFromJson = C40256w1.f156614a.fromJson(reader, customScalarAdapters);
        } else {
            geoURIFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("MailToURI"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            mailToURIFromJson = C40200m2.f156423a.fromJson(reader, customScalarAdapters);
        } else {
            mailToURIFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TelURI"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            telURIFromJson = C40262x2.f156637a.fromJson(reader, customScalarAdapters);
        } else {
            telURIFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("SelfReferencedURI"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            selfReferencedURIFromJson = C40242t2.f156581a.fromJson(reader, customScalarAdapters);
        }
        SelfReferencedURI selfReferencedURI = selfReferencedURIFromJson;
        if (strFromJson2 != null) {
            return new CommunicationPreferencesURI(strFromJson, strFromJson2, httpURIFromJson, geoURIFromJson, mailToURIFromJson, telURIFromJson, selfReferencedURI);
        }
        C46471f.m146418a(reader, "value");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationPreferencesURI value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("value");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getValue());
        if (value.getHttpURI() != null) {
            C40266y1.f156645a.toJson(writer, customScalarAdapters, value.getHttpURI());
        }
        if (value.getGeoURI() != null) {
            C40256w1.f156614a.toJson(writer, customScalarAdapters, value.getGeoURI());
        }
        if (value.getMailToURI() != null) {
            C40200m2.f156423a.toJson(writer, customScalarAdapters, value.getMailToURI());
        }
        if (value.getTelURI() != null) {
            C40262x2.f156637a.toJson(writer, customScalarAdapters, value.getTelURI());
        }
        if (value.getSelfReferencedURI() != null) {
            C40242t2.f156581a.toJson(writer, customScalarAdapters, value.getSelfReferencedURI());
        }
    }
}
