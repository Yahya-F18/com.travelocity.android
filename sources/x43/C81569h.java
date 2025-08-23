package x43;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.design.C9671R;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import java.util.ArrayList;
import java.util.List;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import nd3.EGDSToolBarActionItem;
import nd3.EnumC54971t;
import o93.C57201c;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import r93.AbstractC63904f;
import r93.EnumC63903e;
import x43.C81569h;

/* compiled from: EGToolbarRenderer.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJE\u0010\u0012\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0016\u001a\u00020\u0015*\u00020\u00142\u0006\u0010\u0011\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\f\u0010\u0018\u001a\u00020\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u00020\f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lx43/h;", "Lx43/e;", "<init>", "()V", "Lx43/k;", "viewModel", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "", "b", "(Lx43/k;Lcom/expedia/android/design/component/UDSToolbar;)V", "Ln0/d3;", "", "showToolbarTitleState", "Landroidx/compose/ui/platform/ComposeView;", "composableToolbarContainer", "showTransparentToolbar", "isDynamicPaddingEnabled", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx43/k;Ln0/d3;Landroidx/compose/ui/platform/ComposeView;Ln0/d3;Z)V", "Landroid/view/View;", "Lr93/e;", "d", "(Landroid/view/View;ZLandroidx/compose/runtime/a;I)Lr93/e;", "showToolbar", "isToolbarTransparent", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x43.h */
/* loaded from: classes3.dex */
public final class C81569h implements InterfaceC81566e {

    /* compiled from: EGToolbarRenderer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: x43.h$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceViewOnClickListenerC81572k f337154d;

        /* renamed from: e */
        public final /* synthetic */ C81569h f337155e;

        /* renamed from: f */
        public final /* synthetic */ ComposeView f337156f;

        /* renamed from: g */
        public final /* synthetic */ boolean f337157g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f337158h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53426d3<Boolean> f337159i;

        /* renamed from: j */
        public final /* synthetic */ ComposeView f337160j;

        /* compiled from: EGToolbarRenderer.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: x43.h$a$a, reason: collision with other inner class name */
        public static final class C90300a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ EnumC63903e f337161d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceViewOnClickListenerC81572k f337162e;

            /* renamed from: f */
            public final /* synthetic */ ComposeView f337163f;

            /* renamed from: g */
            public final /* synthetic */ List<EGDSToolBarActionItem> f337164g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f337165h;

            /* renamed from: i */
            public final /* synthetic */ InterfaceC53426d3<Boolean> f337166i;

            public C90300a(EnumC63903e enumC63903e, InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, ComposeView composeView, List<EGDSToolBarActionItem> list, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53426d3<Boolean> interfaceC53426d32) {
                this.f337161d = enumC63903e;
                this.f337162e = interfaceViewOnClickListenerC81572k;
                this.f337163f = composeView;
                this.f337164g = list;
                this.f337165h = interfaceC53426d3;
                this.f337166i = interfaceC53426d32;
            }

            /* renamed from: i */
            public static final Unit m258270i(InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, ComposeView composeView) {
                interfaceViewOnClickListenerC81572k.onClick(composeView);
                return Unit.f159932a;
            }

            /* renamed from: k */
            public static final Unit m258271k(InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, ComposeView composeView, EGDSToolBarActionItem it) {
                DrawableResource.ResIdHolder icon;
                Intrinsics.checkNotNullParameter(it, "it");
                List<InterfaceViewOnClickListenerC81563b> rightActionItem = interfaceViewOnClickListenerC81572k.getRightActionItem();
                if (rightActionItem != null) {
                    for (InterfaceViewOnClickListenerC81563b interfaceViewOnClickListenerC81563b : rightActionItem) {
                        if (Intrinsics.m123810e(it.getIconResource(), (interfaceViewOnClickListenerC81563b == null || (icon = interfaceViewOnClickListenerC81563b.getIcon()) == null) ? null : Integer.valueOf(icon.getId())) && interfaceViewOnClickListenerC81563b != null) {
                            interfaceViewOnClickListenerC81563b.onClick(composeView);
                        }
                    }
                }
                return Unit.f159932a;
            }

            /* renamed from: h */
            public final void m258272h(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1963381108, i14, -1, "com.egcomponents.topviewnavigation.EGToolbarRendererImpl.bind.<anonymous>.<anonymous>.<anonymous> (EGToolbarRenderer.kt:111)");
                }
                AbstractC63904f aVar = (!a.m258266k(this.f337165h) || a.m258265i(this.f337166i)) ? new AbstractC63904f.a(this.f337161d) : new AbstractC63904f.c(this.f337161d);
                DrawableResource.ResIdHolder navIcon = this.f337162e.getNavIcon();
                EnumC54971t enumC54971t = (navIcon == null || navIcon.getId() != C18515R.drawable.icon__close) ? EnumC54971t.f217475e : EnumC54971t.f217476f;
                DrawableResource.ResIdHolder navIcon2 = this.f337162e.getNavIcon();
                String contentDescription = navIcon2 != null ? navIcon2.getContentDescription() : null;
                interfaceC3048a.mo12271u(631149080);
                if (contentDescription == null) {
                    contentDescription = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getString(C9671R.string.toolbar_nav_icon_cont_desc);
                    Intrinsics.checkNotNullExpressionValue(contentDescription, "getString(...)");
                }
                String str = contentDescription;
                interfaceC3048a.mo12262r();
                String primaryText = this.f337162e.getPrimaryText();
                if (!a.m258265i(this.f337166i)) {
                    primaryText = null;
                }
                if (primaryText == null) {
                    primaryText = "";
                }
                String secondaryText = this.f337162e.getSecondaryText();
                if (!a.m258265i(this.f337166i) || secondaryText == null || secondaryText.length() <= 0) {
                    secondaryText = null;
                }
                interfaceC3048a.mo12271u(631143834);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f337162e) | interfaceC3048a.mo12203Q(this.f337163f);
                final InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k = this.f337162e;
                final ComposeView composeView = this.f337163f;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: x43.f
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C81569h.a.C90300a.m258270i(interfaceViewOnClickListenerC81572k, composeView);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                List<EGDSToolBarActionItem> list = this.f337164g;
                interfaceC3048a.mo12271u(631163650);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f337162e) | interfaceC3048a.mo12203Q(this.f337163f);
                final InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k2 = this.f337162e;
                final ComposeView composeView2 = this.f337163f;
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: x43.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C81569h.a.C90300a.m258271k(interfaceViewOnClickListenerC81572k2, composeView2, (EGDSToolBarActionItem) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                C57201c.m178344b(aVar, enumC54971t, null, function0, primaryText, secondaryText, null, false, str, null, list, (Function1) objMo12199O2, null, interfaceC3048a, AbstractC63904f.f254818c, 0, 4804);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m258272h(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, C81569h c81569h, ComposeView composeView, boolean z14, InterfaceC53426d3<Boolean> interfaceC53426d3, InterfaceC53426d3<Boolean> interfaceC53426d32, ComposeView composeView2) {
            this.f337154d = interfaceViewOnClickListenerC81572k;
            this.f337155e = c81569h;
            this.f337156f = composeView;
            this.f337157g = z14;
            this.f337158h = interfaceC53426d3;
            this.f337159i = interfaceC53426d32;
            this.f337160j = composeView2;
        }

        /* renamed from: i */
        public static final boolean m258265i(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: k */
        public static final boolean m258266k(InterfaceC53426d3<Boolean> interfaceC53426d3) {
            return interfaceC53426d3.getValue().booleanValue();
        }

        /* renamed from: h */
        public final void m258267h(InterfaceC3048a interfaceC3048a, int i14) {
            List listM123527n;
            String str;
            DrawableResource.ResIdHolder icon;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-43382071, i14, -1, "com.egcomponents.topviewnavigation.EGToolbarRendererImpl.bind.<anonymous>.<anonymous> (EGToolbarRenderer.kt:97)");
            }
            interfaceC3048a.mo12271u(-1960960776);
            Object obj = this.f337158h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                interfaceC3048a.mo12187I(obj);
            } else {
                obj = objMo12199O;
            }
            InterfaceC53426d3 interfaceC53426d3 = (InterfaceC53426d3) obj;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1960958247);
            Object obj2 = this.f337159i;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                interfaceC3048a.mo12187I(obj2);
            } else {
                obj2 = objMo12199O2;
            }
            InterfaceC53426d3 interfaceC53426d32 = (InterfaceC53426d3) obj2;
            interfaceC3048a.mo12262r();
            List<InterfaceViewOnClickListenerC81563b> rightActionItem = this.f337154d.getRightActionItem();
            if (rightActionItem != null) {
                List<InterfaceViewOnClickListenerC81563b> list = rightActionItem;
                listM123527n = new ArrayList(C41064g.m123540y(list, 10));
                for (InterfaceViewOnClickListenerC81563b interfaceViewOnClickListenerC81563b : list) {
                    Integer numValueOf = null;
                    String text = interfaceViewOnClickListenerC81563b != null ? interfaceViewOnClickListenerC81563b.getText() : null;
                    if (interfaceViewOnClickListenerC81563b != null && (text = interfaceViewOnClickListenerC81563b.getAccessibilityData()) != null) {
                        str = text;
                    } else if (interfaceViewOnClickListenerC81563b != null) {
                        String text2 = interfaceViewOnClickListenerC81563b.getText();
                        str = text2;
                    } else {
                        str = null;
                    }
                    if (interfaceViewOnClickListenerC81563b != null && (icon = interfaceViewOnClickListenerC81563b.getIcon()) != null) {
                        numValueOf = Integer.valueOf(icon.getId());
                    }
                    listM123527n.add(new EGDSToolBarActionItem(null, numValueOf, text, str, null, false, null, 113, null));
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            kotlin.Function0.m31514c(C76975c.m241308e(1963381108, true, new C90300a(this.f337155e.m258262d(this.f337156f, this.f337157g, interfaceC3048a, ComposeView.f19384f), this.f337154d, this.f337160j, listM123527n, interfaceC53426d32, interfaceC53426d3), interfaceC3048a, 54), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m258267h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @Override // x43.InterfaceC81566e
    /* renamed from: a */
    public void mo258258a(InterfaceViewOnClickListenerC81572k viewModel, @NotNull InterfaceC53426d3<Boolean> showToolbarTitleState, @NotNull ComposeView composableToolbarContainer, @NotNull InterfaceC53426d3<Boolean> showTransparentToolbar, boolean isDynamicPaddingEnabled) {
        Intrinsics.checkNotNullParameter(showToolbarTitleState, "showToolbarTitleState");
        Intrinsics.checkNotNullParameter(composableToolbarContainer, "composableToolbarContainer");
        Intrinsics.checkNotNullParameter(showTransparentToolbar, "showTransparentToolbar");
        if (viewModel == null) {
            return;
        }
        composableToolbarContainer.setVisibility(0);
        composableToolbarContainer.setContent(C76975c.m241306c(-43382071, true, new a(viewModel, this, composableToolbarContainer, isDynamicPaddingEnabled, showToolbarTitleState, showTransparentToolbar, composableToolbarContainer)));
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    @Override // x43.InterfaceC81566e
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void mo258259b(x43.InterfaceViewOnClickListenerC81572k r5, com.expedia.android.design.component.UDSToolbar r6) {
        /*
            r4 = this;
            if (r5 != 0) goto L4
            goto La8
        L4:
            if (r6 == 0) goto La8
            android.content.Context r4 = r6.getContext()
            if (r4 != 0) goto Le
            goto La8
        Le:
            r6.setNavigationOnClickListener(r5)
            android.content.res.Resources r0 = r4.getResources()
            int r1 = com.expediagroup.egds.tokens.C18515R.dimen.elevation__0
            float r0 = r0.getDimension(r1)
            r6.setElevation(r0)
            com.expedia.bookings.data.DrawableResource$ResIdHolder r0 = r5.getNavIcon()
            r1 = 0
            if (r0 == 0) goto L45
            int r2 = r0.getId()
            android.graphics.drawable.Drawable r2 = p005a3.C0149a.getDrawable(r4, r2)
            r6.setNavIcon(r2)
            java.lang.String r0 = r0.getContentDescription()
            if (r0 != 0) goto L41
            int r0 = com.expedia.android.design.C9671R.string.toolbar_nav_icon_cont_desc
            java.lang.String r0 = r4.getString(r0)
            java.lang.String r4 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
        L41:
            r6.setNavIconContentDescription(r0)
            goto L48
        L45:
            r6.setNavIcon(r1)
        L48:
            android.view.Menu r4 = r6.getMenu()
            if (r4 == 0) goto L51
            r4.clear()
        L51:
            java.util.List r4 = r5.getRightActionItem()
            if (r4 == 0) goto La8
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.util.ArrayList r5 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.C41064g.m123540y(r4, r0)
            r5.<init>(r0)
            java.util.Iterator r4 = r4.iterator()
        L68:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r4.next()
            x43.b r0 = (x43.InterfaceViewOnClickListenerC81563b) r0
            android.view.Menu r2 = r6.getMenu()
            if (r2 == 0) goto La3
            if (r0 == 0) goto L81
            java.lang.String r3 = r0.getText()
            goto L82
        L81:
            r3 = r1
        L82:
            if (r3 != 0) goto L86
            java.lang.String r3 = ""
        L86:
            android.view.MenuItem r2 = r2.add(r3)
            if (r2 == 0) goto La3
            if (r0 == 0) goto L95
            x43.a r3 = x43.C81562a.f337147a
            com.egcomponents.toolbarmenuitem.EGToolbarMenuItemView r0 = r3.mo258257a(r6, r0)
            goto L96
        L95:
            r0 = r1
        L96:
            android.view.MenuItem r0 = r2.setActionView(r0)
            if (r0 == 0) goto La3
            r2 = 2
            r0.setShowAsAction(r2)
            kotlin.Unit r0 = kotlin.Unit.f159932a
            goto La4
        La3:
            r0 = r1
        La4:
            r5.add(r0)
            goto L68
        La8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: x43.C81569h.mo258259b(x43.k, com.expedia.android.design.component.UDSToolbar):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final r93.EnumC63903e m258262d(android.view.View r3, boolean r4, androidx.compose.runtime.InterfaceC3048a r5, int r6) {
        /*
            r2 = this;
            r2 = 1659590435(0x62eb5723, float:2.1706319E21)
            r5.mo12271u(r2)
            boolean r0 = androidx.compose.runtime.C3049b.m12463J()
            if (r0 == 0) goto L12
            r0 = -1
            java.lang.String r1 = "com.egcomponents.topviewnavigation.EGToolbarRendererImpl.horizontalPageMargin (EGToolbarRenderer.kt:142)"
            androidx.compose.runtime.C3049b.m12472S(r2, r6, r0, r1)
        L12:
            androidx.fragment.app.FragmentActivity r2 = com.expedia.android.design.extensions.ViewExtensionsKt.getParentActivity(r3)
            r3 = 0
            if (r2 != 0) goto L1b
            r2 = 0
            goto L23
        L1b:
            int r2 = vq1.C78237t.m245750d(r2, r5, r3)
            m0.d r2 = p420m0.C45725d.m144057m(r2)
        L23:
            if (r4 == 0) goto L3c
            m0.d$a r4 = p420m0.C45725d.INSTANCE
            int r4 = r4.m144069d()
            if (r2 != 0) goto L2e
            goto L36
        L2e:
            int r2 = r2.getValue()
            boolean r3 = p420m0.C45725d.m144061t(r2, r4)
        L36:
            if (r3 == 0) goto L39
            goto L3c
        L39:
            r93.e r2 = r93.EnumC63903e.f254814f
            goto L3e
        L3c:
            r93.e r2 = r93.EnumC63903e.f254813e
        L3e:
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L47
            androidx.compose.runtime.C3049b.m12471R()
        L47:
            r5.mo12262r()
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: x43.C81569h.m258262d(android.view.View, boolean, androidx.compose.runtime.a, int):r93.e");
    }
}
