package p003a1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: AutofillTree.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u0004\u0018\u00010\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00040\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"La1/i;", "", "<init>", "()V", "La1/h;", "autofillNode", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(La1/h;)V", "", "id", "", "value", "b", "(ILjava/lang/String;)Lkotlin/Unit;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Map;", "()Ljava/util/Map;", "children", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: a1.i */
/* loaded from: classes.dex */
public final class C0100i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Map<Integer, C0099h> children = new LinkedHashMap();

    @NotNull
    /* renamed from: a */
    public final Map<Integer, C0099h> m289a() {
        return this.children;
    }

    /* renamed from: b */
    public final Unit m290b(int id4, @NotNull String value) {
        Function1<String, Unit> function1M285f;
        C0099h c0099h = this.children.get(Integer.valueOf(id4));
        if (c0099h == null || (function1M285f = c0099h.m285f()) == null) {
            return null;
        }
        function1M285f.invoke(value);
        return Unit.f159932a;
    }

    /* renamed from: c */
    public final void m291c(@NotNull C0099h autofillNode) {
        this.children.put(Integer.valueOf(autofillNode.getId()), autofillNode);
    }
}
