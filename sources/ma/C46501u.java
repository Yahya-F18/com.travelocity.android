package ma;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionalElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CompiledGraphQL.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\u0001\u000bB;\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u0004¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0010\u001a\u0004\b\u000b\u0010\u0011R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lma/u;", "Lma/z;", "", "typeCondition", "", "possibleTypes", "Lma/r;", ConditionalElement.JSON_PROPERTY_CONDITION, "selections", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", "Ljava/util/List;", "()Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.u */
/* loaded from: classes12.dex */
public final class C46501u extends AbstractC46511z {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String typeCondition;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final List<String> possibleTypes;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final List<CompiledCondition> condition;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final List<AbstractC46511z> selections;

    /* compiled from: CompiledGraphQL.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\u00002\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u001b\u0010\u000e\u001a\u00020\u00002\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u0004¢\u0006\u0004\b\u000e\u0010\u000bJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R(\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0018\u0010\u0017\"\u0004\b\u0019\u0010\u001aR(\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lma/u$a;", "", "", "typeCondition", "", "possibleTypes", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "Lma/r;", ConditionalElement.JSON_PROPERTY_CONDITION, "b", "(Ljava/util/List;)Lma/u$a;", "Lma/z;", "selections", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/u;", "Ljava/lang/String;", "getTypeCondition", "()Ljava/lang/String;", "Ljava/util/List;", "getPossibleTypes", "()Ljava/util/List;", "getCondition", "setCondition", "(Ljava/util/List;)V", "d", "getSelections", "setSelections", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.u$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String typeCondition;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public final List<String> possibleTypes;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public List<CompiledCondition> condition;

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public List<? extends AbstractC46511z> selections;

        public a(@NotNull String typeCondition, @NotNull List<String> possibleTypes) {
            Intrinsics.checkNotNullParameter(typeCondition, "typeCondition");
            Intrinsics.checkNotNullParameter(possibleTypes, "possibleTypes");
            this.typeCondition = typeCondition;
            this.possibleTypes = possibleTypes;
            this.condition = C41063f.m123527n();
            this.selections = C41063f.m123527n();
        }

        @NotNull
        /* renamed from: a */
        public final C46501u m146494a() {
            return new C46501u(this.typeCondition, this.possibleTypes, this.condition, this.selections);
        }

        @NotNull
        /* renamed from: b */
        public final a m146495b(@NotNull List<CompiledCondition> condition) {
            Intrinsics.checkNotNullParameter(condition, "condition");
            this.condition = condition;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m146496c(@NotNull List<? extends AbstractC46511z> selections) {
            Intrinsics.checkNotNullParameter(selections, "selections");
            this.selections = selections;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C46501u(@NotNull String typeCondition, @NotNull List<String> possibleTypes, @NotNull List<CompiledCondition> condition, @NotNull List<? extends AbstractC46511z> selections) {
        super(null);
        Intrinsics.checkNotNullParameter(typeCondition, "typeCondition");
        Intrinsics.checkNotNullParameter(possibleTypes, "possibleTypes");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(selections, "selections");
        this.typeCondition = typeCondition;
        this.possibleTypes = possibleTypes;
        this.condition = condition;
        this.selections = selections;
    }

    @NotNull
    /* renamed from: a */
    public final List<CompiledCondition> m146490a() {
        return this.condition;
    }

    @NotNull
    /* renamed from: b */
    public final List<String> m146491b() {
        return this.possibleTypes;
    }

    @NotNull
    /* renamed from: c */
    public final List<AbstractC46511z> m146492c() {
        return this.selections;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getTypeCondition() {
        return this.typeCondition;
    }
}
