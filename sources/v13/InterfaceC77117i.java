package v13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: LinkAction.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Lv13/i;", "", "Lv13/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv13/q;", "resource", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: v13.i */
/* loaded from: classes3.dex */
public interface InterfaceC77117i {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f313220a;

    /* compiled from: LinkAction.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lv13/i$a;", "", "<init>", "()V", "Lv13/q;", "resource", "Lv13/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lv13/q;)Lv13/i;", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: v13.i$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f313220a = new Companion();

        /* compiled from: LinkAction.kt */
        @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"v13/i$a$a", "Lv13/i;", "Lv13/q;", "b", "Lv13/q;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lv13/q;", "resource", "ui_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
        /* renamed from: v13.i$a$a, reason: collision with other inner class name */
        public static final class C90212a implements InterfaceC77117i {

            /* renamed from: b, reason: from kotlin metadata */
            public final AbstractC77125q resource;

            public C90212a(AbstractC77125q abstractC77125q) {
                this.resource = abstractC77125q;
            }

            @Override // v13.InterfaceC77117i
            /* renamed from: a, reason: from getter */
            public AbstractC77125q getResource() {
                return this.resource;
            }
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC77117i m241888a(AbstractC77125q resource) {
            return new C90212a(resource);
        }
    }

    /* renamed from: a */
    AbstractC77125q getResource();
}
