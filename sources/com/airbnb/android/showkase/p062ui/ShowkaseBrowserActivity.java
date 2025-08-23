package com.airbnb.android.showkase.p062ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.airbnb.android.showkase.exceptions.ShowkaseException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p636u9.InterfaceC75087i;
import p636u9.ShowkaseBrowserColor;
import p636u9.ShowkaseBrowserComponent;
import p636u9.ShowkaseBrowserScreenMetadata;
import p636u9.ShowkaseBrowserTypography;
import p636u9.ShowkaseElementsMetadata;
import p658v0.C76975c;
import p667v9.C77424h;
import p667v9.C77432p;

/* compiled from: ShowkaseBrowserActivity.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Lcom/airbnb/android/showkase/ui/ShowkaseBrowserActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "classKey", "Lu9/h;", "getShowkaseProviderElements", "(Ljava/lang/String;)Lu9/h;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Companion", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "showkase_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* loaded from: classes12.dex */
public final class ShowkaseBrowserActivity extends AppCompatActivity {
    public static final int $stable = 0;

    @NotNull
    private static final String AUTOGEN_CLASS_NAME = "Codegen";

    @NotNull
    private static final String SHOWKASE_ROOT_MODULE_KEY = "SHOWKASE_ROOT_MODULE";

    /* compiled from: ShowkaseBrowserActivity.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\u000b¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"", "invoke", "(Landroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: com.airbnb.android.showkase.ui.ShowkaseBrowserActivity$b */
    public static final class C8596b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: e */
        public final /* synthetic */ String f43528e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8596b(String str) {
            super(2);
            this.f43528e = str;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
            if ((i14 & 11) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-695351285, i14, -1, "com.airbnb.android.showkase.ui.ShowkaseBrowserActivity.onCreate.<anonymous> (ShowkaseBrowserActivity.kt:25)");
            }
            ShowkaseElementsMetadata showkaseProviderElements = ShowkaseBrowserActivity.this.getShowkaseProviderElements(this.f43528e);
            List<ShowkaseBrowserComponent> listM235370a = showkaseProviderElements.m235370a();
            List<ShowkaseBrowserColor> listM235371b = showkaseProviderElements.m235371b();
            List<ShowkaseBrowserTypography> listM235372c = showkaseProviderElements.m235372c();
            interfaceC3048a.mo12197N(-492369756);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(new ShowkaseBrowserScreenMetadata(null, null, null, null, false, null, 63, null), null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12221Z();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            if (listM235370a.isEmpty() && listM235371b.isEmpty() && listM235372c.isEmpty()) {
                interfaceC3048a.mo12197N(-1589905920);
                C77432p.m242976a("There were no elements that were annotated with either @ShowkaseComposable, @ShowkaseTypography or @ShowkaseColor. If you think this is a mistake, file an issue at https://github.com/airbnb/Showkase/issues", interfaceC3048a, 6);
                interfaceC3048a.mo12221Z();
            } else {
                interfaceC3048a.mo12197N(-1589906276);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj : listM235370a) {
                    String group = ((ShowkaseBrowserComponent) obj).getGroup();
                    Object arrayList = linkedHashMap.get(group);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        linkedHashMap.put(group, arrayList);
                    }
                    ((List) arrayList).add(obj);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Object obj2 : listM235371b) {
                    String colorGroup = ((ShowkaseBrowserColor) obj2).getColorGroup();
                    Object arrayList2 = linkedHashMap2.get(colorGroup);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                        linkedHashMap2.put(colorGroup, arrayList2);
                    }
                    ((List) arrayList2).add(obj2);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                for (Object obj3 : listM235372c) {
                    String typographyGroup = ((ShowkaseBrowserTypography) obj3).getTypographyGroup();
                    Object arrayList3 = linkedHashMap3.get(typographyGroup);
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                        linkedHashMap3.put(typographyGroup, arrayList3);
                    }
                    ((List) arrayList3).add(obj3);
                }
                C77424h.m242893g(linkedHashMap, linkedHashMap2, linkedHashMap3, interfaceC53449i1, interfaceC3048a, 3656);
                interfaceC3048a.mo12221Z();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ShowkaseElementsMetadata getShowkaseProviderElements(String classKey) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        try {
            Object objNewInstance = Class.forName(classKey + AUTOGEN_CLASS_NAME).getDeclaredConstructor(null).newInstance(null);
            Intrinsics.m123813h(objNewInstance, "null cannot be cast to non-null type com.airbnb.android.showkase.models.ShowkaseProvider");
            ShowkaseElementsMetadata showkaseElementsMetadataM235376a = ((InterfaceC75087i) objNewInstance).m235376a();
            return new ShowkaseElementsMetadata(showkaseElementsMetadataM235376a.m235374e(), showkaseElementsMetadataM235376a.m235373d(), showkaseElementsMetadataM235376a.m235375f());
        } catch (ClassNotFoundException unused) {
            return new ShowkaseElementsMetadata(null, null, null, 7, null);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) throws ShowkaseException {
        String string;
        super.onCreate(savedInstanceState);
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString(SHOWKASE_ROOT_MODULE_KEY)) == null) {
            throw new ShowkaseException("Missing key in bundle. Please start this activity by using the intent returned by the ShowkaseBrowserActivity.getIntent() method.");
        }
        C21021e.m61612b(this, null, C76975c.m241306c(-695351285, true, new C8596b(string)), 1, null);
    }
}
