package androidx.view;

import android.app.Application;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p692w4.C78840f;
import p764y4.C84775d;
import p764y4.C84778g;

/* compiled from: ViewModelProvider.android.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\b\u0016\u0018\u0000 \u001e2\u00020\u0001:\u0005\u0018\u001e\u001c\u0015!B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B#\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u0004\u0010\fB\u0011\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0004\u0010\u000fB\u0019\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0004\u0010\u0010J(\u0010\u0015\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0087\u0002¢\u0006\u0004\b\u0015\u0010\u0016J(\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0097\u0002¢\u0006\u0004\b\u0018\u0010\u0019J0\u0010\u001c\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0087\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ0\u0010\u001e\u001a\u00028\u0000\"\b\b\u0000\u0010\u0012*\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017H\u0097\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010 ¨\u0006\""}, m122960d2 = {"Landroidx/lifecycle/g1;", "", "Lw4/f;", "impl", "<init>", "(Lw4/f;)V", "Landroidx/lifecycle/h1;", PlaceTypes.STORE, "Landroidx/lifecycle/g1$c;", "factory", "Lw4/a;", "defaultCreationExtras", "(Landroidx/lifecycle/h1;Landroidx/lifecycle/g1$c;Lw4/a;)V", "Landroidx/lifecycle/i1;", "owner", "(Landroidx/lifecycle/i1;)V", "(Landroidx/lifecycle/i1;Landroidx/lifecycle/g1$c;)V", "Landroidx/lifecycle/d1;", "T", "Lkotlin/reflect/KClass;", "modelClass", "d", "(Lkotlin/reflect/KClass;)Landroidx/lifecycle/d1;", "Ljava/lang/Class;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Lkotlin/reflect/KClass;)Landroidx/lifecycle/d1;", "b", "(Ljava/lang/String;Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Lw4/f;", "e", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.lifecycle.g1 */
/* loaded from: classes.dex */
public class C4095g1 {

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    @JvmField
    @NotNull
    public static final AbstractC78835a.b<String> f22510c = C84778g.a.f349147a;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C78840f impl;

    /* compiled from: ViewModelProvider.android.kt */
    @Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Landroidx/lifecycle/g1$b;", "", "<init>", "()V", "Landroidx/lifecycle/i1;", "owner", "Landroidx/lifecycle/g1$c;", "factory", "Lw4/a;", "extras", "Landroidx/lifecycle/g1;", "b", "(Landroidx/lifecycle/i1;Landroidx/lifecycle/g1$c;Lw4/a;)Landroidx/lifecycle/g1;", "Landroidx/lifecycle/h1;", PlaceTypes.STORE, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/h1;Landroidx/lifecycle/g1$c;Lw4/a;)Landroidx/lifecycle/g1;", "Lw4/a$b;", "", "VIEW_MODEL_KEY", "Lw4/a$b;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.g1$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: c */
        public static /* synthetic */ C4095g1 m18695c(Companion companion, InterfaceC4101i1 interfaceC4101i1, c cVar, AbstractC78835a abstractC78835a, int i14, Object obj) {
            if ((i14 & 2) != 0) {
                cVar = C84778g.f349146a.m266808d(interfaceC4101i1);
            }
            if ((i14 & 4) != 0) {
                abstractC78835a = C84778g.f349146a.m266807c(interfaceC4101i1);
            }
            return companion.m18697b(interfaceC4101i1, cVar, abstractC78835a);
        }

        @JvmStatic
        @NotNull
        /* renamed from: a */
        public final C4095g1 m18696a(@NotNull C4098h1 store, @NotNull c factory, @NotNull AbstractC78835a extras) {
            Intrinsics.checkNotNullParameter(store, "store");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new C4095g1(store, factory, extras);
        }

        @JvmStatic
        @NotNull
        /* renamed from: b */
        public final C4095g1 m18697b(@NotNull InterfaceC4101i1 owner, @NotNull c factory, @NotNull AbstractC78835a extras) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            Intrinsics.checkNotNullParameter(factory, "factory");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return new C4095g1(owner.getViewModelStore(), factory, extras);
        }

        public Companion() {
        }
    }

    /* compiled from: ViewModelProvider.android.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000 \r2\u00020\u0001:\u0001\rJ'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J/\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010\nJ/\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0006\u0010\fø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u000eÀ\u0006\u0001"}, m122960d2 = {"Landroidx/lifecycle/g1$c;", "", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Lw4/a;", "extras", "(Ljava/lang/Class;Lw4/a;)Landroidx/lifecycle/d1;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Lw4/a;)Landroidx/lifecycle/d1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.g1$c */
    public interface c {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = Companion.f22517a;

        /* compiled from: ViewModelProvider.android.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Landroidx/lifecycle/g1$c$a;", "", "<init>", "()V", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.lifecycle.g1$c$a, reason: from kotlin metadata */
        public static final class Companion {

            /* renamed from: a */
            public static final /* synthetic */ Companion f22517a = new Companion();
        }

        @NotNull
        default <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return (T) C84778g.f349146a.m266810f();
        }

        @NotNull
        default <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass, @NotNull AbstractC78835a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(modelClass);
        }

        @NotNull
        default <T extends AbstractC4086d1> T create(@NotNull KClass<T> modelClass, @NotNull AbstractC78835a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(JvmClassMappingKt.m123762b(modelClass), extras);
        }
    }

    /* compiled from: ViewModelProvider.android.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000 \u000f2\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\b\u0010\fJ/\u0010\b\u001a\u00028\u0000\"\b\b\u0000\u0010\u0005*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\b\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Landroidx/lifecycle/g1$d;", "Landroidx/lifecycle/g1$c;", "<init>", "()V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "Lw4/a;", "extras", "(Ljava/lang/Class;Lw4/a;)Landroidx/lifecycle/d1;", "Lkotlin/reflect/KClass;", "(Lkotlin/reflect/KClass;Lw4/a;)Landroidx/lifecycle/d1;", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.g1$d */
    public static class d implements c {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        @JvmField
        @NotNull
        public static final AbstractC78835a.b<String> VIEW_MODEL_KEY = C84778g.a.f349147a;
        private static d _instance;

        /* compiled from: ViewModelProvider.android.kt */
        @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\b\u001a\u00020\u00048GX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0007\u0010\u0003\u001a\u0004\b\u0005\u0010\u0006R\u001a\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0018\u0010\r\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Landroidx/lifecycle/g1$d$a;", "", "<init>", "()V", "Landroidx/lifecycle/g1$d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/lifecycle/g1$d;", "getInstance$annotations", "instance", "Lw4/a$b;", "", "VIEW_MODEL_KEY", "Lw4/a$b;", "_instance", "Landroidx/lifecycle/g1$d;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.lifecycle.g1$d$a, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @NotNull
            /* renamed from: a */
            public final d m18698a() {
                if (d._instance == null) {
                    d._instance = new d();
                }
                d dVar = d._instance;
                Intrinsics.m123812g(dVar);
                return dVar;
            }

            public Companion() {
            }
        }

        @NotNull
        public static final d getInstance() {
            return INSTANCE.m18698a();
        }

        @Override // androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return (T) C84775d.f349141a.m266796a(modelClass);
        }

        @Override // androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass, @NotNull AbstractC78835a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(modelClass);
        }

        @Override // androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull KClass<T> modelClass, @NotNull AbstractC78835a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            return (T) create(JvmClassMappingKt.m123762b(modelClass), extras);
        }
    }

    /* compiled from: ViewModelProvider.android.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Landroidx/lifecycle/g1$e;", "", "<init>", "()V", "Landroidx/lifecycle/d1;", "viewModel", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/lifecycle/d1;)V", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.g1$e */
    public static class e {
        /* renamed from: a */
        public void mo18622a(@NotNull AbstractC4086d1 viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C4095g1(@NotNull C4098h1 store, @NotNull c factory) {
        this(store, factory, null, 4, null);
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }

    @NotNull
    /* renamed from: a */
    public <T extends AbstractC4086d1> T m18687a(@NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) m18690d(JvmClassMappingKt.m123765e(modelClass));
    }

    @NotNull
    /* renamed from: b */
    public <T extends AbstractC4086d1> T m18688b(@NotNull String key, @NotNull Class<T> modelClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) this.impl.m247565a(JvmClassMappingKt.m123765e(modelClass), key);
    }

    @NotNull
    /* renamed from: c */
    public final <T extends AbstractC4086d1> T m18689c(@NotNull String key, @NotNull KClass<T> modelClass) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) this.impl.m247565a(modelClass, key);
    }

    @NotNull
    /* renamed from: d */
    public final <T extends AbstractC4086d1> T m18690d(@NotNull KClass<T> modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        return (T) C78840f.m247564b(this.impl, modelClass, null, 2, null);
    }

    /* compiled from: ViewModelProvider.android.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 \u00142\u00020\u0001:\u0001\u0016B\u001b\b\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\t\b\u0016¢\u0006\u0004\b\u0006\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\tJ/\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0010\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH\u0016¢\u0006\u0004\b\u0010\u0010\u0012J/\u0010\u0014\u001a\u00028\u0000\"\b\b\u0000\u0010\u000b*\u00020\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0006\u0010\u0013\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/lifecycle/g1$a;", "Landroidx/lifecycle/g1$d;", "Landroid/app/Application;", "application", "", "unused", "<init>", "(Landroid/app/Application;I)V", "()V", "(Landroid/app/Application;)V", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "Lw4/a;", "extras", "create", "(Ljava/lang/Class;Lw4/a;)Landroidx/lifecycle/d1;", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "app", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Class;Landroid/app/Application;)Landroidx/lifecycle/d1;", "b", "Landroid/app/Application;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.lifecycle.g1$a */
    public static class a extends d {

        /* renamed from: d */
        public static a f22513d;

        /* renamed from: b, reason: from kotlin metadata */
        public final Application application;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: e */
        @JvmField
        @NotNull
        public static final AbstractC78835a.b<Application> f22514e = new C89249a();

        /* compiled from: ViewModelProvider.android.kt */
        @Metadata(m122959d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m122960d2 = {"androidx/lifecycle/g1$a$a", "Lw4/a$b;", "Landroid/app/Application;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.lifecycle.g1$a$a, reason: collision with other inner class name */
        public static final class C89249a implements AbstractC78835a.b<Application> {
        }

        /* compiled from: ViewModelProvider.android.kt */
        @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\t8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0018\u0010\f\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Landroidx/lifecycle/g1$a$b;", "", "<init>", "()V", "Landroid/app/Application;", "application", "Landroidx/lifecycle/g1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/app/Application;)Landroidx/lifecycle/g1$a;", "Lw4/a$b;", "APPLICATION_KEY", "Lw4/a$b;", "_instance", "Landroidx/lifecycle/g1$a;", "lifecycle-viewmodel_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
        /* renamed from: androidx.lifecycle.g1$a$b, reason: from kotlin metadata */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @JvmStatic
            @NotNull
            /* renamed from: a */
            public final a m18694a(@NotNull Application application) {
                Intrinsics.checkNotNullParameter(application, "application");
                if (a.f22513d == null) {
                    a.f22513d = new a(application);
                }
                a aVar = a.f22513d;
                Intrinsics.m123812g(aVar);
                return aVar;
            }

            public Companion() {
            }
        }

        public a(Application application, int i14) {
            this.application = application;
        }

        /* renamed from: c */
        public final <T extends AbstractC4086d1> T m18693c(Class<T> modelClass, Application app2) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            if (!C4078b.class.isAssignableFrom(modelClass)) {
                return (T) super.create(modelClass);
            }
            try {
                T tNewInstance = modelClass.getConstructor(Application.class).newInstance(app2);
                Intrinsics.checkNotNullExpressionValue(tNewInstance, "{\n                try {\n…          }\n            }");
                return tNewInstance;
            } catch (IllegalAccessException e14) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e14);
            } catch (InstantiationException e15) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e15);
            } catch (NoSuchMethodException e16) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e16);
            } catch (InvocationTargetException e17) {
                throw new RuntimeException("Cannot create an instance of " + modelClass, e17);
            }
        }

        @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass, @NotNull AbstractC78835a extras) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Intrinsics.checkNotNullParameter(extras, "extras");
            if (this.application != null) {
                return (T) create(modelClass);
            }
            Application application = (Application) extras.mo247557a(f22514e);
            if (application != null) {
                return (T) m18693c(modelClass, application);
            }
            if (C4078b.class.isAssignableFrom(modelClass)) {
                throw new IllegalArgumentException("CreationExtras must have an application by `APPLICATION_KEY`");
            }
            return (T) super.create(modelClass);
        }

        public a() {
            this(null, 0);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull Application application) {
            this(application, 0);
            Intrinsics.checkNotNullParameter(application, "application");
        }

        @Override // androidx.view.C4095g1.d, androidx.view.C4095g1.c
        @NotNull
        public <T extends AbstractC4086d1> T create(@NotNull Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            Application application = this.application;
            if (application != null) {
                return (T) m18693c(modelClass, application);
            }
            throw new UnsupportedOperationException("AndroidViewModelFactory constructed with empty constructor works only with create(modelClass: Class<T>, extras: CreationExtras).");
        }
    }

    public C4095g1(C78840f c78840f) {
        this.impl = c78840f;
    }

    public /* synthetic */ C4095g1(C4098h1 c4098h1, c cVar, AbstractC78835a abstractC78835a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4098h1, cVar, (i14 & 4) != 0 ? AbstractC78835a.a.f323498b : abstractC78835a);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C4095g1(@NotNull C4098h1 store, @NotNull c factory, @NotNull AbstractC78835a defaultCreationExtras) {
        this(new C78840f(store, factory, defaultCreationExtras));
        Intrinsics.checkNotNullParameter(store, "store");
        Intrinsics.checkNotNullParameter(factory, "factory");
        Intrinsics.checkNotNullParameter(defaultCreationExtras, "defaultCreationExtras");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C4095g1(@NotNull InterfaceC4101i1 owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        C4098h1 viewModelStore = owner.getViewModelStore();
        C84778g c84778g = C84778g.f349146a;
        this(viewModelStore, c84778g.m266808d(owner), c84778g.m266807c(owner));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C4095g1(@NotNull InterfaceC4101i1 owner, @NotNull c factory) {
        this(owner.getViewModelStore(), factory, C84778g.f349146a.m266807c(owner));
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(factory, "factory");
    }
}
