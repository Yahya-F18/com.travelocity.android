package p058c9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21375c;

/* compiled from: Query.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0006\b&\u0018\u0000*\n\b\u0000\u0010\u0002 \u0001*\u00020\u00012\u00020\u0001B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00010\t\"\u0004\b\u0001\u0010\b2\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\t0\u0003H&¢\u0006\u0004\b\n\u0010\u000bJ\u0013\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\r\u0010\u000eR#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00028\u00000\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lc9/b;", "", "RowType", "Lkotlin/Function1;", "Ld9/c;", "mapper", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "R", "Ld9/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Ld9/b;", "", "b", "()Ljava/util/List;", "Lkotlin/jvm/functions/Function1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkotlin/jvm/functions/Function1;", "runtime"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: c9.b */
/* loaded from: classes12.dex */
public abstract class AbstractC7635b<RowType> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<InterfaceC21375c, RowType> mapper;

    /* compiled from: Query.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0002\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\u0004\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m122960d2 = {"", "RowType", "Ld9/c;", "cursor", "Ld9/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ld9/c;)Ld9/b;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: c9.b$a */
    public static final class a extends Lambda implements Function1<InterfaceC21375c, InterfaceC21374b<List<RowType>>> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC7635b<RowType> f39281d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(AbstractC7635b<? extends RowType> abstractC7635b) {
            super(1);
            this.f39281d = abstractC7635b;
        }

        @Override // kotlin.jvm.functions.Function1
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC21374b<List<RowType>> invoke(@NotNull InterfaceC21375c cursor) {
            Intrinsics.checkNotNullParameter(cursor, "cursor");
            ArrayList arrayList = new ArrayList();
            while (cursor.next().getValue().booleanValue()) {
                arrayList.add(this.f39281d.m31729c().invoke(cursor));
            }
            return InterfaceC21374b.b.m62742a(InterfaceC21374b.b.m62743b(arrayList));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC7635b(@NotNull Function1<? super InterfaceC21375c, ? extends RowType> mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.mapper = mapper;
    }

    @NotNull
    /* renamed from: a */
    public abstract <R> InterfaceC21374b<R> mo31727a(@NotNull Function1<? super InterfaceC21375c, ? extends InterfaceC21374b<R>> mapper);

    @NotNull
    /* renamed from: b */
    public final List<RowType> m31728b() {
        return (List) mo31727a(new a(this)).getValue();
    }

    @NotNull
    /* renamed from: c */
    public final Function1<InterfaceC21375c, RowType> m31729c() {
        return this.mapper;
    }
}
