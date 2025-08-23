package de;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.pc2;
import md0.pw0;
import md0.qw0;
import nd0.C54432mb;
import nd0.C54469nb;
import nd0.C54811wk;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FallBackImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lde/d0;", "Lma/a;", "Lde/c0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lde/c0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lde/c0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: de.d0 */
/* loaded from: classes12.dex */
public final class C21653d0 implements InterfaceC46460a<FallBack> {

    /* renamed from: a */
    @NotNull
    public static final C21653d0 f74889a = new C21653d0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "operation", GrowthMobileProviderImpl.MESSAGE, "moduleName", "signals", "serverSignals");

    /* renamed from: c */
    public static final int f74891c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FallBack fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        pw0 pw0VarFromJson = null;
        qw0 qw0VarFromJson = null;
        String strFromJson = null;
        pc2 pc2VarFromJson = null;
        List listFromJson = null;
        List listFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                pw0VarFromJson = C54432mb.f216831a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                qw0VarFromJson = C54469nb.f216869a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                pc2VarFromJson = C54811wk.f217211a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C21657f0.f74919a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson2 = C46463b.m146337a(C46463b.m146339c(C21655e0.f74895a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (pw0VarFromJson == null) {
            C46471f.m146418a(reader, "type");
            throw new KotlinNothingValueException();
        }
        if (qw0VarFromJson == null) {
            C46471f.m146418a(reader, "operation");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
            throw new KotlinNothingValueException();
        }
        if (pc2VarFromJson == null) {
            C46471f.m146418a(reader, "moduleName");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "signals");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 != null) {
            return new FallBack(pw0VarFromJson, qw0VarFromJson, strFromJson, pc2VarFromJson, listFromJson, listFromJson2);
        }
        C46471f.m146418a(reader, "serverSignals");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FallBack value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C54432mb.f216831a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("operation");
        C54469nb.f216869a.toJson(writer, customScalarAdapters, value.getOperation());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("moduleName");
        C54811wk.f217211a.toJson(writer, customScalarAdapters, value.getModuleName());
        writer.mo193593r0("signals");
        C46463b.m146337a(C46463b.m146339c(C21657f0.f74919a, true)).toJson(writer, customScalarAdapters, value.m63594e());
        writer.mo193593r0("serverSignals");
        C46463b.m146337a(C46463b.m146339c(C21655e0.f74895a, true)).toJson(writer, customScalarAdapters, value.m63593d());
    }
}
