package ma;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompiledGraphQL.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001:\u0001\tB%\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0018\u00010\u0001j\u0002`\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\t\u0010\u000bR#\u0010\u0006\u001a\u000e\u0012\n\u0012\b\u0018\u00010\u0001j\u0002`\u00050\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lma/p;", "", "Lma/q;", "definition", "Lma/w0;", "Lcom/apollographql/apollo/api/CompiledValue;", "value", "<init>", "(Lma/q;Lma/w0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/q;", "()Lma/q;", "b", "Lma/w0;", "()Lma/w0;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.p */
/* loaded from: classes12.dex */
public final class C46491p {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C46493q definition;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final AbstractC46506w0<Object> value;

    /* compiled from: CompiledGraphQL.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\b\u001a\u00020\u00002\f\u0010\u0007\u001a\b\u0018\u00010\u0001j\u0002`\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR\"\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0018\u00010\u0001j\u0002`\u00060\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lma/p$a;", "", "Lma/q;", "definition", "<init>", "(Lma/q;)V", "Lcom/apollographql/apollo/api/CompiledValue;", "value", "b", "(Ljava/lang/Object;)Lma/p$a;", "Lma/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/p;", "Lma/q;", "Lma/w0;", "Lma/w0;", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.p$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final C46493q definition;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public AbstractC46506w0<? extends Object> value;

        public a(@NotNull C46493q definition) {
            Intrinsics.checkNotNullParameter(definition, "definition");
            this.definition = definition;
            this.value = AbstractC46506w0.INSTANCE.m146517a();
        }

        @NotNull
        /* renamed from: a */
        public final C46491p m146462a() {
            return new C46491p(this.definition, this.value, null);
        }

        @NotNull
        /* renamed from: b */
        public final a m146463b(Object value) {
            this.value = AbstractC46506w0.INSTANCE.m146518b(value);
            return this;
        }
    }

    public /* synthetic */ C46491p(C46493q c46493q, AbstractC46506w0 abstractC46506w0, DefaultConstructorMarker defaultConstructorMarker) {
        this(c46493q, abstractC46506w0);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final C46493q getDefinition() {
        return this.definition;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<Object> m146461b() {
        return this.value;
    }

    public C46491p(C46493q c46493q, AbstractC46506w0<? extends Object> abstractC46506w0) {
        this.definition = c46493q;
        this.value = abstractC46506w0;
    }
}
