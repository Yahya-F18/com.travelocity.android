package p058c9;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21375c;
import p173d9.InterfaceC21376d;

/* compiled from: Query.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0002\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BS\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0007\u0012\u0006\u0010\f\u001a\u00020\u0007\u0012\u0006\u0010\r\u001a\u00020\u0007\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00028\u00000\u000e¢\u0006\u0004\b\u0011\u0010\u0012J5\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00010\u0014\"\u0004\b\u0001\u0010\u00132\u0018\u0010\u0010\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00140\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u001c\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0014\u0010\u000b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\f\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010 R\u0014\u0010\r\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010 ¨\u0006#"}, m122960d2 = {"Lc9/f;", "", "RowType", "Lc9/c;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "", "queryKeys", "Ld9/d;", "driver", "fileName", PillElement.JSON_PROPERTY_LABEL, "query", "Lkotlin/Function1;", "Ld9/c;", "mapper", "<init>", "(I[Ljava/lang/String;Ld9/d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "R", "Ld9/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Ld9/b;", "toString", "()Ljava/lang/String;", "b", "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[Ljava/lang/String;", "d", "Ld9/d;", "e", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "g", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: c9.f */
/* loaded from: classes12.dex */
public final class C7639f<RowType> extends AbstractC7636c<RowType> {

    /* renamed from: b, reason: from kotlin metadata */
    public final int identifier;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String[] queryKeys;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21376d driver;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final String fileName;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final String label;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final String query;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7639f(int i14, @NotNull String[] queryKeys, @NotNull InterfaceC21376d driver, @NotNull String fileName, @NotNull String label, @NotNull String query, @NotNull Function1<? super InterfaceC21375c, ? extends RowType> mapper) {
        super(mapper);
        Intrinsics.checkNotNullParameter(queryKeys, "queryKeys");
        Intrinsics.checkNotNullParameter(driver, "driver");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.identifier = i14;
        this.queryKeys = queryKeys;
        this.driver = driver;
        this.fileName = fileName;
        this.label = label;
        this.query = query;
    }

    @Override // p058c9.AbstractC7635b
    @NotNull
    /* renamed from: a */
    public <R> InterfaceC21374b<R> mo31727a(@NotNull Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return this.driver.mo62749F(Integer.valueOf(this.identifier), this.query, mapper, 0, null);
    }

    @NotNull
    public String toString() {
        return this.fileName + ':' + this.label;
    }
}
