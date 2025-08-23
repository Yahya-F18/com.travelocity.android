package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: Composers.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Ltw3/q;", "sb", "Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "Ltw3/j;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltw3/q;Lsw3/b;)Ltw3/j;", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.n */
/* loaded from: classes11.dex */
public final class C74345n {
    @NotNull
    /* renamed from: a */
    public static final C74337j m234270a(@NotNull InterfaceC74351q sb4, @NotNull AbstractC70099b json) {
        Intrinsics.checkNotNullParameter(sb4, "sb");
        Intrinsics.checkNotNullParameter(json, "json");
        return json.getConfiguration().getPrettyPrint() ? new C74343m(sb4, json) : new C74337j(sb4);
    }
}
