package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: StringJsonLexer.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Lsw3/b;", TypeaheadConstants.RESPONSE_FORMAT, "", "source", "Ltw3/n0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsw3/b;Ljava/lang/String;)Ltw3/n0;", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.o0 */
/* loaded from: classes11.dex */
public final class C74348o0 {
    @NotNull
    /* renamed from: a */
    public static final C74346n0 m234273a(@NotNull AbstractC70099b json, @NotNull String source) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(source, "source");
        return !json.getConfiguration().getAllowComments() ? new C74346n0(source) : new C74350p0(source);
    }
}
