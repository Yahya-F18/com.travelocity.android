package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: FontFamilyResolver.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bp\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0007\bR\u0014\u0010\u0006\u001a\u00020\u00038&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u0082\u0001\u0002\t\nø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000bÀ\u0006\u0001"}, m122960d2 = {"Lc2/w0;", "Ln0/d3;", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "cacheable", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "Lc2/w0$a;", "Lc2/w0$b;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.w0 */
/* loaded from: classes.dex */
public interface InterfaceC7421w0 extends InterfaceC53426d3<Object> {

    /* compiled from: FontFamilyResolver.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\u00038\u0016X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lc2/w0$a;", "Lc2/w0;", "Ln0/d3;", "", "Lc2/i;", "current", "<init>", "(Lc2/i;)V", "d", "Lc2/i;", "getCurrent$ui_text_release", "()Lc2/i;", "getValue", "()Ljava/lang/Object;", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "cacheable", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: c2.w0$a */
    public static final class a implements InterfaceC7421w0, InterfaceC53426d3<Object> {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final C7392i current;

        public a(@NotNull C7392i c7392i) {
            this.current = c7392i;
        }

        @Override // kotlin.InterfaceC7421w0
        /* renamed from: c */
        public boolean getCacheable() {
            return this.current.getCacheable();
        }

        @Override // kotlin.InterfaceC53426d3
        @NotNull
        public Object getValue() {
            return this.current.getValue();
        }
    }

    /* renamed from: c */
    boolean getCacheable();

    /* compiled from: FontFamilyResolver.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lc2/w0$b;", "Lc2/w0;", "", "value", "", "cacheable", "<init>", "(Ljava/lang/Object;Z)V", "d", "Ljava/lang/Object;", "getValue", "()Ljava/lang/Object;", "e", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: c2.w0$b */
    public static final class b implements InterfaceC7421w0 {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final Object value;

        /* renamed from: e, reason: from kotlin metadata */
        public final boolean cacheable;

        public b(@NotNull Object obj, boolean z14) {
            this.value = obj;
            this.cacheable = z14;
        }

        @Override // kotlin.InterfaceC7421w0
        /* renamed from: c, reason: from getter */
        public boolean getCacheable() {
            return this.cacheable;
        }

        @Override // kotlin.InterfaceC53426d3
        @NotNull
        public Object getValue() {
            return this.value;
        }

        public /* synthetic */ b(Object obj, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(obj, (i14 & 2) != 0 ? true : z14);
        }
    }
}
