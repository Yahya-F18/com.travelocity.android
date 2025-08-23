package zc3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.C18376R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSPillAttributes.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0006\t\nB\u0015\b\u0004\u0012\n\b\u0001\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lzc3/b;", "", "", "actionIcon", "<init>", "(Ljava/lang/Integer;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzc3/b$a;", "Lzc3/b$b;", "Lzc3/b$c;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: zc3.b */
/* loaded from: classes7.dex */
public abstract class AbstractC87105b {

    /* renamed from: a, reason: from kotlin metadata */
    public final Integer actionIcon;

    /* compiled from: EGDSPillAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lzc3/b$a;", "Lzc3/b;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: zc3.b$a */
    public static final class a extends AbstractC87105b {

        /* renamed from: b */
        @NotNull
        public static final a f360154b = new a();

        public a() {
            super(Integer.valueOf(C18376R.drawable.icon__close), null);
        }
    }

    /* compiled from: EGDSPillAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lzc3/b$b;", "Lzc3/b;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: zc3.b$b */
    public static final class b extends AbstractC87105b {

        /* renamed from: b */
        @NotNull
        public static final b f360155b = new b();

        /* JADX WARN: Multi-variable type inference failed */
        public b() {
            super(null, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: EGDSPillAttributes.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lzc3/b$c;", "Lzc3/b;", "<init>", "()V", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: zc3.b$c */
    public static final class c extends AbstractC87105b {

        /* renamed from: b */
        @NotNull
        public static final c f360156b = new c();

        public c() {
            super(Integer.valueOf(C18376R.drawable.icon__expand_more), null);
        }
    }

    public /* synthetic */ AbstractC87105b(Integer num, DefaultConstructorMarker defaultConstructorMarker) {
        this(num);
    }

    /* renamed from: a, reason: from getter */
    public final Integer getActionIcon() {
        return this.actionIcon;
    }

    public AbstractC87105b(Integer num) {
        this.actionIcon = num;
    }
}
