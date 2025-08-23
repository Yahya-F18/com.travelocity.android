package ar2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0007"}, m122960d2 = {"Lar2/b;", "", "Lar2/c;", "getSelection", "()Lar2/c;", "selection", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ar2.b */
/* loaded from: classes2.dex */
public interface InterfaceC5119b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f27782a;

    /* compiled from: FilterAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lar2/b$a;", "", "<init>", "()V", "Lar2/c;", "selection", "Lar2/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lar2/c;)Lar2/b;", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ar2.b$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f27782a = new Companion();

        /* compiled from: FilterAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001a\u0010\u0007\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"ar2/b$a$a", "Lar2/b;", "Lar2/c;", "b", "Lar2/c;", "getSelection", "()Lar2/c;", "selection", "sort-and-filter_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ar2.b$a$a, reason: collision with other inner class name */
        public static final class C89285a implements InterfaceC5119b {

            /* renamed from: b, reason: from kotlin metadata */
            public final AbstractC5120c selection;

            public C89285a(AbstractC5120c abstractC5120c) {
                this.selection = abstractC5120c;
            }

            @Override // ar2.InterfaceC5119b
            public AbstractC5120c getSelection() {
                return this.selection;
            }
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC5119b m24122a(@NotNull AbstractC5120c selection) {
            Intrinsics.checkNotNullParameter(selection, "selection");
            return new C89285a(selection);
        }
    }

    @NotNull
    AbstractC5120c getSelection();
}
