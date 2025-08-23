package androidx.compose.foundation.text;

import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import org.jetbrains.annotations.NotNull;
import p724x1.Placeholder;

/* compiled from: InlineTextContent.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR#\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\u000e\u001a\u0004\b\n\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/foundation/text/m;", "", "Lx1/x;", "placeholder", "Lkotlin/Function1;", "", "", "children", "<init>", "(Lx1/x;Lkotlin/jvm/functions/Function3;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lx1/x;", "b", "()Lx1/x;", "Lkotlin/jvm/functions/Function3;", "()Lkotlin/jvm/functions/Function3;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.m */
/* loaded from: classes.dex */
public final class C2574m {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Placeholder placeholder;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final Function3<String, InterfaceC3048a, Integer, Unit> children;

    /* JADX WARN: Multi-variable type inference failed */
    public C2574m(@NotNull Placeholder placeholder, @NotNull Function3<? super String, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
        this.placeholder = placeholder;
        this.children = function3;
    }

    @NotNull
    /* renamed from: a */
    public final Function3<String, InterfaceC3048a, Integer, Unit> m9828a() {
        return this.children;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Placeholder getPlaceholder() {
        return this.placeholder;
    }
}
