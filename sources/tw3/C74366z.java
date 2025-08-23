package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56356q;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;
import sw3.InterfaceC70125t;

/* compiled from: JsonStreams.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a;\u0010\t\u001a\u00020\b\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00028\u0000H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"T", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Ltw3/q;", "writer", "Lnw3/q;", "serializer", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsw3/b;Ltw3/q;Lnw3/q;Ljava/lang/Object;)V", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.z */
/* loaded from: classes11.dex */
public final class C74366z {
    /* renamed from: a */
    public static final <T> void m234331a(@NotNull AbstractC70099b json, @NotNull InterfaceC74351q writer, @NotNull InterfaceC56356q<? super T> serializer, T t14) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        new C74342l0(writer, json, EnumC74360u0.f300357f, new InterfaceC70125t[EnumC74360u0.m234308b().size()]).mo196967f(serializer, t14);
    }
}
