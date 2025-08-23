package p058c9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21375c;
import p173d9.InterfaceC21376d;

/* compiled from: Query.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ai\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "RowType", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "", "queryKeys", "Ld9/d;", "driver", "fileName", PillElement.JSON_PROPERTY_LABEL, "query", "Lkotlin/Function1;", "Ld9/c;", "mapper", "Lc9/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I[Ljava/lang/String;Ld9/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lc9/c;", "runtime"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: c9.d */
/* loaded from: classes12.dex */
public final class C7637d {
    @NotNull
    /* renamed from: a */
    public static final <RowType> AbstractC7636c<RowType> m31732a(int i14, @NotNull String[] queryKeys, @NotNull InterfaceC21376d driver, @NotNull String fileName, @NotNull String label, @NotNull String query, @NotNull Function1<? super InterfaceC21375c, ? extends RowType> mapper) {
        Intrinsics.checkNotNullParameter(queryKeys, "queryKeys");
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new C7639f(i14, queryKeys, driver, fileName, label, query, mapper);
    }
}
