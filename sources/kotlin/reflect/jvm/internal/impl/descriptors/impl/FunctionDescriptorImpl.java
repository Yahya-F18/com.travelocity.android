package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import com.appsflyer.attribution.RequestError;
import com.expedia.account.presenter.Presenter;
import com.expedia.bookings.fragment.PendingPointsDialogFragment;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.webview.WebViewConstants;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.maps.model.PinConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public abstract class FunctionDescriptorImpl extends DeclarationDescriptorNonRootImpl implements FunctionDescriptor {

    /* renamed from: A */
    public boolean f161217A;

    /* renamed from: B */
    public Collection<? extends FunctionDescriptor> f161218B;

    /* renamed from: C */
    public volatile Function0<Collection<FunctionDescriptor>> f161219C;

    /* renamed from: D */
    public final FunctionDescriptor f161220D;

    /* renamed from: E */
    public final CallableMemberDescriptor.Kind f161221E;

    /* renamed from: F */
    public FunctionDescriptor f161222F;

    /* renamed from: G */
    public Map<CallableDescriptor.UserDataKey<?>, Object> f161223G;

    /* renamed from: h */
    public List<TypeParameterDescriptor> f161224h;

    /* renamed from: i */
    public List<ValueParameterDescriptor> f161225i;

    /* renamed from: j */
    public KotlinType f161226j;

    /* renamed from: k */
    public List<ReceiverParameterDescriptor> f161227k;

    /* renamed from: l */
    public ReceiverParameterDescriptor f161228l;

    /* renamed from: m */
    public ReceiverParameterDescriptor f161229m;

    /* renamed from: n */
    public Modality f161230n;

    /* renamed from: o */
    public DescriptorVisibility f161231o;

    /* renamed from: p */
    public boolean f161232p;

    /* renamed from: q */
    public boolean f161233q;

    /* renamed from: r */
    public boolean f161234r;

    /* renamed from: s */
    public boolean f161235s;

    /* renamed from: t */
    public boolean f161236t;

    /* renamed from: u */
    public boolean f161237u;

    /* renamed from: v */
    public boolean f161238v;

    /* renamed from: w */
    public boolean f161239w;

    /* renamed from: x */
    public boolean f161240x;

    /* renamed from: y */
    public boolean f161241y;

    /* renamed from: z */
    public boolean f161242z;

    public class CopyConfiguration implements FunctionDescriptor.CopyBuilder<FunctionDescriptor> {

        /* renamed from: a */
        @NotNull
        public TypeSubstitution f161243a;

        /* renamed from: b */
        @NotNull
        public DeclarationDescriptor f161244b;

        /* renamed from: c */
        @NotNull
        public Modality f161245c;

        /* renamed from: d */
        @NotNull
        public DescriptorVisibility f161246d;

        /* renamed from: e */
        public FunctionDescriptor f161247e;

        /* renamed from: f */
        @NotNull
        public CallableMemberDescriptor.Kind f161248f;

        /* renamed from: g */
        @NotNull
        public List<ValueParameterDescriptor> f161249g;

        /* renamed from: h */
        @NotNull
        public List<ReceiverParameterDescriptor> f161250h;

        /* renamed from: i */
        public ReceiverParameterDescriptor f161251i;

        /* renamed from: j */
        public ReceiverParameterDescriptor f161252j;

        /* renamed from: k */
        @NotNull
        public KotlinType f161253k;

        /* renamed from: l */
        public Name f161254l;

        /* renamed from: m */
        public boolean f161255m;

        /* renamed from: n */
        public boolean f161256n;

        /* renamed from: o */
        public boolean f161257o;

        /* renamed from: p */
        public boolean f161258p;

        /* renamed from: q */
        public boolean f161259q;

        /* renamed from: r */
        public List<TypeParameterDescriptor> f161260r;

        /* renamed from: s */
        public Annotations f161261s;

        /* renamed from: t */
        public boolean f161262t;

        /* renamed from: u */
        public Map<CallableDescriptor.UserDataKey<?>, Object> f161263u;

        /* renamed from: v */
        public Boolean f161264v;

        /* renamed from: w */
        public boolean f161265w;

        /* renamed from: x */
        public final /* synthetic */ FunctionDescriptorImpl f161266x;

        public CopyConfiguration(@NotNull FunctionDescriptorImpl functionDescriptorImpl, @NotNull TypeSubstitution typeSubstitution, @NotNull DeclarationDescriptor declarationDescriptor, @NotNull Modality modality, @NotNull DescriptorVisibility descriptorVisibility, @NotNull CallableMemberDescriptor.Kind kind, @NotNull List<ValueParameterDescriptor> list, List<ReceiverParameterDescriptor> list2, @NotNull ReceiverParameterDescriptor receiverParameterDescriptor, KotlinType kotlinType, Name name) {
            if (typeSubstitution == null) {
                m125136u(0);
            }
            if (declarationDescriptor == null) {
                m125136u(1);
            }
            if (modality == null) {
                m125136u(2);
            }
            if (descriptorVisibility == null) {
                m125136u(3);
            }
            if (kind == null) {
                m125136u(4);
            }
            if (list == null) {
                m125136u(5);
            }
            if (list2 == null) {
                m125136u(6);
            }
            if (kotlinType == null) {
                m125136u(7);
            }
            this.f161266x = functionDescriptorImpl;
            this.f161247e = null;
            this.f161252j = functionDescriptorImpl.f161229m;
            this.f161255m = true;
            this.f161256n = false;
            this.f161257o = false;
            this.f161258p = false;
            this.f161259q = functionDescriptorImpl.mo124882G0();
            this.f161260r = null;
            this.f161261s = null;
            this.f161262t = functionDescriptorImpl.mo124883U();
            this.f161263u = new LinkedHashMap();
            this.f161264v = null;
            this.f161265w = false;
            this.f161243a = typeSubstitution;
            this.f161244b = declarationDescriptor;
            this.f161245c = modality;
            this.f161246d = descriptorVisibility;
            this.f161248f = kind;
            this.f161249g = list;
            this.f161250h = list2;
            this.f161251i = receiverParameterDescriptor;
            this.f161253k = kotlinType;
            this.f161254l = name;
        }

        /* renamed from: u */
        public static /* synthetic */ void m125136u(int i14) {
            String str;
            int i15;
            switch (i14) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                case 27:
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                case 36:
                case 38:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case ConnectionResult.API_DISABLED /* 23 */:
                case 25:
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case 39:
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
            switch (i14) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                case 27:
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                case 36:
                case 38:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    i15 = 2;
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case ConnectionResult.API_DISABLED /* 23 */:
                case 25:
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case 39:
                default:
                    i15 = 3;
                    break;
            }
            Object[] objArr = new Object[i15];
            switch (i14) {
                case 1:
                    objArr[0] = "newOwner";
                    break;
                case 2:
                    objArr[0] = "newModality";
                    break;
                case 3:
                    objArr[0] = "newVisibility";
                    break;
                case 4:
                case 14:
                    objArr[0] = "kind";
                    break;
                case 5:
                    objArr[0] = "newValueParameterDescriptors";
                    break;
                case 6:
                    objArr[0] = "newContextReceiverParameters";
                    break;
                case 7:
                    objArr[0] = "newReturnType";
                    break;
                case 8:
                    objArr[0] = "owner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                case 27:
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                case 36:
                case 38:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 10:
                    objArr[0] = "modality";
                    break;
                case 12:
                    objArr[0] = "visibility";
                    break;
                case 17:
                    objArr[0] = "name";
                    break;
                case 19:
                case 21:
                    objArr[0] = "parameters";
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    objArr[0] = "type";
                    break;
                case 25:
                    objArr[0] = "contextReceiverParameters";
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    objArr[0] = "additionalAnnotations";
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                default:
                    objArr[0] = "substitution";
                    break;
                case 39:
                    objArr[0] = "userDataKey";
                    break;
            }
            switch (i14) {
                case 9:
                    objArr[1] = "setOwner";
                    break;
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case ConnectionResult.API_DISABLED /* 23 */:
                case 25:
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case 39:
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl$CopyConfiguration";
                    break;
                case 11:
                    objArr[1] = "setModality";
                    break;
                case 13:
                    objArr[1] = "setVisibility";
                    break;
                case 15:
                    objArr[1] = "setKind";
                    break;
                case 16:
                    objArr[1] = "setCopyOverrides";
                    break;
                case 18:
                    objArr[1] = "setName";
                    break;
                case 20:
                    objArr[1] = "setValueParameters";
                    break;
                case 22:
                    objArr[1] = "setTypeParameters";
                    break;
                case 24:
                    objArr[1] = "setReturnType";
                    break;
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                    objArr[1] = "setContextReceiverParameters";
                    break;
                case 27:
                    objArr[1] = "setExtensionReceiverParameter";
                    break;
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                    objArr[1] = "setDispatchReceiverParameter";
                    break;
                case 29:
                    objArr[1] = "setOriginal";
                    break;
                case 30:
                    objArr[1] = "setSignatureChange";
                    break;
                case 31:
                    objArr[1] = "setPreserveSourceElement";
                    break;
                case 32:
                    objArr[1] = "setDropOriginalInContainingParts";
                    break;
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                    objArr[1] = "setHiddenToOvercomeSignatureClash";
                    break;
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                    objArr[1] = "setHiddenForResolutionEverywhereBesideSupercalls";
                    break;
                case 36:
                    objArr[1] = "setAdditionalAnnotations";
                    break;
                case 38:
                    objArr[1] = "setSubstitution";
                    break;
                case 40:
                    objArr[1] = "putUserData";
                    break;
                case RequestError.NO_DEV_KEY /* 41 */:
                    objArr[1] = "getSubstitution";
                    break;
                case 42:
                    objArr[1] = "setJustForTypeSubstitution";
                    break;
            }
            switch (i14) {
                case 8:
                    objArr[2] = "setOwner";
                    break;
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                case 27:
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                case 36:
                case 38:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    break;
                case 10:
                    objArr[2] = "setModality";
                    break;
                case 12:
                    objArr[2] = "setVisibility";
                    break;
                case 14:
                    objArr[2] = "setKind";
                    break;
                case 17:
                    objArr[2] = "setName";
                    break;
                case 19:
                    objArr[2] = "setValueParameters";
                    break;
                case 21:
                    objArr[2] = "setTypeParameters";
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                    objArr[2] = "setReturnType";
                    break;
                case 25:
                    objArr[2] = "setContextReceiverParameters";
                    break;
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                    objArr[2] = "setAdditionalAnnotations";
                    break;
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                    objArr[2] = "setSubstitution";
                    break;
                case 39:
                    objArr[2] = "putUserData";
                    break;
                default:
                    objArr[2] = "<init>";
                    break;
            }
            String str2 = String.format(str, objArr);
            switch (i14) {
                case 9:
                case 11:
                case 13:
                case 15:
                case 16:
                case 18:
                case 20:
                case 22:
                case 24:
                case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                case 27:
                case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
                case 29:
                case 30:
                case 31:
                case 32:
                case WebViewConstants.MINIMUM_LOADER_VALUE_TO_SHOW_CHECKOUT /* 33 */:
                case Presenter.FLAG_SKIP_ANIMATION_TIME /* 34 */:
                case 36:
                case 38:
                case 40:
                case RequestError.NO_DEV_KEY /* 41 */:
                case 42:
                    throw new IllegalStateException(str2);
                case 10:
                case 12:
                case 14:
                case 17:
                case 19:
                case 21:
                case ConnectionResult.API_DISABLED /* 23 */:
                case 25:
                case PendingPointsDialogFragment.HOTEL_DAYS /* 35 */:
                case PinConfig.BITMAP_LENGTH_DP /* 37 */:
                case 39:
                default:
                    throw new IllegalArgumentException(str2);
            }
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: B, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124896l(@NotNull Annotations annotations) {
            if (annotations == null) {
                m125136u(35);
            }
            this.f161261s = annotations;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: C, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124894j(boolean z14) {
            this.f161255m = z14;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: D, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124885a(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f161252j = receiverParameterDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: E, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124897m() {
            this.f161258p = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: F, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124886b(ReceiverParameterDescriptor receiverParameterDescriptor) {
            this.f161251i = receiverParameterDescriptor;
            return this;
        }

        /* renamed from: G */
        public CopyConfiguration m125147G(boolean z14) {
            this.f161264v = Boolean.valueOf(z14);
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: H, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124899o() {
            this.f161262t = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: I, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124889e() {
            this.f161259q = true;
            return this;
        }

        @NotNull
        /* renamed from: J */
        public CopyConfiguration m125150J(boolean z14) {
            this.f161265w = z14;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124903s(@NotNull CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                m125136u(14);
            }
            this.f161248f = kind;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124901q(@NotNull Modality modality) {
            if (modality == null) {
                m125136u(10);
            }
            this.f161245c = modality;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: M, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124890f(@NotNull Name name) {
            if (name == null) {
                m125136u(17);
            }
            this.f161254l = name;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: N, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124893i(CallableMemberDescriptor callableMemberDescriptor) {
            this.f161247e = (FunctionDescriptor) callableMemberDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: O, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124902r(@NotNull DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m125136u(8);
            }
            this.f161244b = declarationDescriptor;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: P, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124891g() {
            this.f161257o = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: Q, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124892h(@NotNull KotlinType kotlinType) {
            if (kotlinType == null) {
                m125136u(23);
            }
            this.f161253k = kotlinType;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: R, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124904t() {
            this.f161256n = true;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: S, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124887c(@NotNull TypeSubstitution typeSubstitution) {
            if (typeSubstitution == null) {
                m125136u(37);
            }
            this.f161243a = typeSubstitution;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: T, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124895k(@NotNull List<TypeParameterDescriptor> list) {
            if (list == null) {
                m125136u(21);
            }
            this.f161260r = list;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: U, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124898n(@NotNull List<ValueParameterDescriptor> list) {
            if (list == null) {
                m125136u(19);
            }
            this.f161249g = list;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: V, reason: merged with bridge method [inline-methods] */
        public CopyConfiguration mo124900p(@NotNull DescriptorVisibility descriptorVisibility) {
            if (descriptorVisibility == null) {
                m125136u(12);
            }
            this.f161246d = descriptorVisibility;
            return this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        public FunctionDescriptor build() {
            return this.f161266x.mo124684M0(this);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor.CopyBuilder
        @NotNull
        /* renamed from: d */
        public <V> FunctionDescriptor.CopyBuilder<FunctionDescriptor> mo124888d(@NotNull CallableDescriptor.UserDataKey<V> userDataKey, V v14) {
            if (userDataKey == null) {
                m125136u(39);
            }
            this.f161263u.put(userDataKey, v14);
            return this;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl$a */
    public class C41167a implements Function0<Collection<FunctionDescriptor>> {

        /* renamed from: d */
        public final /* synthetic */ TypeSubstitutor f161267d;

        public C41167a(TypeSubstitutor typeSubstitutor) {
            this.f161267d = typeSubstitutor;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Collection<FunctionDescriptor> invoke() {
            SmartList smartList = new SmartList();
            Iterator<? extends FunctionDescriptor> it = FunctionDescriptorImpl.this.mo124812g().iterator();
            while (it.hasNext()) {
                smartList.add(it.next().mo124820c(this.f161267d));
            }
            return smartList;
        }
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl$b */
    public static class C41168b implements Function0<List<VariableDescriptor>> {

        /* renamed from: d */
        public final /* synthetic */ List f161269d;

        public C41168b(List list) {
            this.f161269d = list;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public List<VariableDescriptor> invoke() {
            return this.f161269d;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FunctionDescriptorImpl(@NotNull DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, @NotNull Annotations annotations, @NotNull Name name, @NotNull CallableMemberDescriptor.Kind kind, @NotNull SourceElement sourceElement) {
        super(declarationDescriptor, annotations, name, sourceElement);
        if (declarationDescriptor == null) {
            m125114r0(0);
        }
        if (annotations == null) {
            m125114r0(1);
        }
        if (name == null) {
            m125114r0(2);
        }
        if (kind == null) {
            m125114r0(3);
        }
        if (sourceElement == null) {
            m125114r0(4);
        }
        this.f161231o = DescriptorVisibilities.f160989i;
        this.f161232p = false;
        this.f161233q = false;
        this.f161234r = false;
        this.f161235s = false;
        this.f161236t = false;
        this.f161237u = false;
        this.f161238v = false;
        this.f161239w = false;
        this.f161240x = false;
        this.f161241y = false;
        this.f161242z = true;
        this.f161217A = false;
        this.f161218B = null;
        this.f161219C = null;
        this.f161222F = null;
        this.f161223G = null;
        this.f161220D = functionDescriptor == null ? this : functionDescriptor;
        this.f161221E = kind;
    }

    /* renamed from: O0 */
    public static List<ValueParameterDescriptor> m125111O0(FunctionDescriptor functionDescriptor, @NotNull List<ValueParameterDescriptor> list, @NotNull TypeSubstitutor typeSubstitutor) {
        if (list == null) {
            m125114r0(28);
        }
        if (typeSubstitutor == null) {
            m125114r0(29);
        }
        return m125112P0(functionDescriptor, list, typeSubstitutor, false, false, null);
    }

    /* renamed from: P0 */
    public static List<ValueParameterDescriptor> m125112P0(FunctionDescriptor functionDescriptor, @NotNull List<ValueParameterDescriptor> list, @NotNull TypeSubstitutor typeSubstitutor, boolean z14, boolean z15, boolean[] zArr) {
        if (list == null) {
            m125114r0(30);
        }
        if (typeSubstitutor == null) {
            m125114r0(31);
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (ValueParameterDescriptor valueParameterDescriptor : list) {
            KotlinType type = valueParameterDescriptor.getType();
            Variance variance = Variance.f163860i;
            KotlinType kotlinTypeM129690p = typeSubstitutor.m129690p(type, variance);
            KotlinType kotlinTypeMo124986C0 = valueParameterDescriptor.mo124986C0();
            KotlinType kotlinTypeM129690p2 = kotlinTypeMo124986C0 == null ? null : typeSubstitutor.m129690p(kotlinTypeMo124986C0, variance);
            if (kotlinTypeM129690p == null) {
                return null;
            }
            if ((kotlinTypeM129690p != valueParameterDescriptor.getType() || kotlinTypeMo124986C0 != kotlinTypeM129690p2) && zArr != null) {
                zArr[0] = true;
            }
            arrayList.add(ValueParameterDescriptorImpl.m125301L0(functionDescriptor, z14 ? null : valueParameterDescriptor, valueParameterDescriptor.getIndex(), valueParameterDescriptor.getAnnotations(), valueParameterDescriptor.getName(), kotlinTypeM129690p, valueParameterDescriptor.mo124988S(), valueParameterDescriptor.mo124990z0(), valueParameterDescriptor.mo124989x0(), kotlinTypeM129690p2, z15 ? valueParameterDescriptor.mo124660i() : SourceElement.f161032a, valueParameterDescriptor instanceof ValueParameterDescriptorImpl.WithDestructuringDeclaration ? new C41168b(((ValueParameterDescriptorImpl.WithDestructuringDeclaration) valueParameterDescriptor).m125307Q0()) : null));
        }
        return arrayList;
    }

    /* renamed from: d1 */
    private void m125113d1(FunctionDescriptor functionDescriptor) {
        this.f161222F = functionDescriptor;
    }

    /* renamed from: r0 */
    private static /* synthetic */ void m125114r0(int i14) {
        String str;
        int i15;
        switch (i14) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case ConnectionResult.API_DISABLED /* 23 */:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
                str = "@NotNull method %s.%s must not return null";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                break;
        }
        switch (i14) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case ConnectionResult.API_DISABLED /* 23 */:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
                i15 = 2;
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                i15 = 3;
                break;
        }
        Object[] objArr = new Object[i15];
        switch (i14) {
            case 1:
                objArr[0] = "annotations";
                break;
            case 2:
                objArr[0] = "name";
                break;
            case 3:
                objArr[0] = "kind";
                break;
            case 4:
                objArr[0] = "source";
                break;
            case 5:
                objArr[0] = "contextReceiverParameters";
                break;
            case 6:
                objArr[0] = "typeParameters";
                break;
            case 7:
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 30:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 8:
            case 10:
                objArr[0] = "visibility";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case ConnectionResult.API_DISABLED /* 23 */:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 11:
                objArr[0] = "unsubstitutedReturnType";
                break;
            case 12:
                objArr[0] = "extensionReceiverParameter";
                break;
            case 17:
                objArr[0] = "overriddenDescriptors";
                break;
            case 22:
                objArr[0] = "originalSubstitutor";
                break;
            case 24:
            case 29:
            case 31:
                objArr[0] = "substitutor";
                break;
            case 25:
                objArr[0] = "configuration";
                break;
            default:
                objArr[0] = "containingDeclaration";
                break;
        }
        switch (i14) {
            case 9:
                objArr[1] = "initialize";
                break;
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/FunctionDescriptorImpl";
                break;
            case 13:
                objArr[1] = "getContextReceiverParameters";
                break;
            case 14:
                objArr[1] = "getOverriddenDescriptors";
                break;
            case 15:
                objArr[1] = "getModality";
                break;
            case 16:
                objArr[1] = "getVisibility";
                break;
            case 18:
                objArr[1] = "getTypeParameters";
                break;
            case 19:
                objArr[1] = "getValueParameters";
                break;
            case 20:
                objArr[1] = "getOriginal";
                break;
            case 21:
                objArr[1] = "getKind";
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
                objArr[1] = "newCopyBuilder";
                break;
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
                objArr[1] = "copy";
                break;
            case 27:
                objArr[1] = "getSourceToUseForCopy";
                break;
        }
        switch (i14) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "initialize";
                break;
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case ConnectionResult.API_DISABLED /* 23 */:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
                break;
            case 10:
                objArr[2] = "setVisibility";
                break;
            case 11:
                objArr[2] = "setReturnType";
                break;
            case 12:
                objArr[2] = "setExtensionReceiverParameter";
                break;
            case 17:
                objArr[2] = "setOverriddenDescriptors";
                break;
            case 22:
                objArr[2] = "substitute";
                break;
            case 24:
                objArr[2] = "newCopyBuilder";
                break;
            case 25:
                objArr[2] = "doSubstitute";
                break;
            case Constants.MAX_NUMBER_OF_DAYS_SELECTED /* 28 */:
            case 29:
            case 30:
            case 31:
                objArr[2] = "getSubstitutedValueParameters";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        switch (i14) {
            case 9:
            case 13:
            case 14:
            case 15:
            case 16:
            case 18:
            case 19:
            case 20:
            case 21:
            case ConnectionResult.API_DISABLED /* 23 */:
            case PinConfig.BITMAP_WIDTH_DP /* 26 */:
            case 27:
                throw new IllegalStateException(str2);
            case 10:
            case 11:
            case 12:
            case 17:
            case 22:
            case 24:
            case 25:
            default:
                throw new IllegalArgumentException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* renamed from: A0 */
    public FunctionDescriptor mo124881A0() {
        return this.f161222F;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: D0 */
    public List<ReceiverParameterDescriptor> mo124808D0() {
        List<ReceiverParameterDescriptor> list = this.f161227k;
        if (list == null) {
            m125114r0(13);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* renamed from: G0 */
    public boolean mo124882G0() {
        return this.f161239w;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: K0 */
    public FunctionDescriptor mo124817g0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, boolean z14) {
        FunctionDescriptor functionDescriptorBuild = mo124884n().mo124902r(declarationDescriptor).mo124901q(modality).mo124900p(descriptorVisibility).mo124903s(kind).mo124894j(z14).build();
        if (functionDescriptorBuild == null) {
            m125114r0(26);
        }
        return functionDescriptorBuild;
    }

    @NotNull
    /* renamed from: L0 */
    public abstract FunctionDescriptorImpl mo124683L0(@NotNull DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, @NotNull CallableMemberDescriptor.Kind kind, Name name, @NotNull Annotations annotations, @NotNull SourceElement sourceElement);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* renamed from: M0 */
    public FunctionDescriptor mo124684M0(@NotNull CopyConfiguration copyConfiguration) {
        ?? r15;
        ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl;
        FunctionDescriptor functionDescriptor;
        KotlinType kotlinTypeM129690p;
        if (copyConfiguration == null) {
            m125114r0(25);
        }
        boolean[] zArr = new boolean[1];
        Annotations annotationsM125016a = copyConfiguration.f161261s != null ? AnnotationsKt.m125016a(getAnnotations(), copyConfiguration.f161261s) : getAnnotations();
        DeclarationDescriptor declarationDescriptor = copyConfiguration.f161244b;
        FunctionDescriptor functionDescriptor2 = copyConfiguration.f161247e;
        FunctionDescriptorImpl functionDescriptorImplMo124683L0 = mo124683L0(declarationDescriptor, functionDescriptor2, copyConfiguration.f161248f, copyConfiguration.f161254l, annotationsM125016a, m125115N0(copyConfiguration.f161257o, functionDescriptor2));
        List<TypeParameterDescriptor> typeParameters = copyConfiguration.f161260r == null ? getTypeParameters() : copyConfiguration.f161260r;
        zArr[0] = zArr[0] | (!typeParameters.isEmpty());
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorM129495c = DescriptorSubstitutor.m129495c(typeParameters, copyConfiguration.f161243a, functionDescriptorImplMo124683L0, arrayList, zArr);
        ReceiverParameterDescriptor receiverParameterDescriptor = null;
        if (typeSubstitutorM129495c == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        if (!copyConfiguration.f161250h.isEmpty()) {
            int i14 = 0;
            for (ReceiverParameterDescriptor receiverParameterDescriptor2 : copyConfiguration.f161250h) {
                KotlinType kotlinTypeM129690p2 = typeSubstitutorM129495c.m129690p(receiverParameterDescriptor2.getType(), Variance.f163860i);
                if (kotlinTypeM129690p2 == null) {
                    return null;
                }
                int i15 = i14 + 1;
                arrayList2.add(DescriptorFactory.m128567b(functionDescriptorImplMo124683L0, kotlinTypeM129690p2, ((ImplicitContextReceiver) receiverParameterDescriptor2.getValue()).mo129004a(), receiverParameterDescriptor2.getAnnotations(), i14));
                zArr[0] = zArr[0] | (kotlinTypeM129690p2 != receiverParameterDescriptor2.getType());
                i14 = i15;
            }
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = copyConfiguration.f161251i;
        if (receiverParameterDescriptor3 != null) {
            KotlinType kotlinTypeM129690p3 = typeSubstitutorM129495c.m129690p(receiverParameterDescriptor3.getType(), Variance.f163860i);
            if (kotlinTypeM129690p3 == null) {
                return null;
            }
            ReceiverParameterDescriptorImpl receiverParameterDescriptorImpl2 = new ReceiverParameterDescriptorImpl(functionDescriptorImplMo124683L0, new ExtensionReceiver(functionDescriptorImplMo124683L0, kotlinTypeM129690p3, copyConfiguration.f161251i.getValue()), copyConfiguration.f161251i.getAnnotations());
            zArr[0] = (kotlinTypeM129690p3 != copyConfiguration.f161251i.getType()) | zArr[0];
            r15 = 0;
            receiverParameterDescriptorImpl = receiverParameterDescriptorImpl2;
        } else {
            r15 = 0;
            receiverParameterDescriptorImpl = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor4 = copyConfiguration.f161252j;
        if (receiverParameterDescriptor4 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo124820c = receiverParameterDescriptor4.mo124820c(typeSubstitutorM129495c);
            if (receiverParameterDescriptorMo124820c == null) {
                return null;
            }
            zArr[r15] = zArr[r15] | (receiverParameterDescriptorMo124820c != copyConfiguration.f161252j ? true : r15);
            functionDescriptor = null;
            receiverParameterDescriptor = receiverParameterDescriptorMo124820c;
        } else {
            functionDescriptor = null;
        }
        List<ValueParameterDescriptor> listM125112P0 = m125112P0(functionDescriptorImplMo124683L0, copyConfiguration.f161249g, typeSubstitutorM129495c, copyConfiguration.f161258p, copyConfiguration.f161257o, zArr);
        if (listM125112P0 == null || (kotlinTypeM129690p = typeSubstitutorM129495c.m129690p(copyConfiguration.f161253k, Variance.f163861j)) == null) {
            return functionDescriptor;
        }
        boolean z14 = zArr[r15] | (kotlinTypeM129690p != copyConfiguration.f161253k ? true : r15);
        zArr[r15] = z14;
        if (!z14 && copyConfiguration.f161265w) {
            return this;
        }
        functionDescriptorImplMo124683L0.mo125117R0(receiverParameterDescriptorImpl, receiverParameterDescriptor, arrayList2, arrayList, listM125112P0, kotlinTypeM129690p, copyConfiguration.f161245c, copyConfiguration.f161246d);
        functionDescriptorImplMo124683L0.m125130f1(this.f161232p);
        functionDescriptorImplMo124683L0.m125128c1(this.f161233q);
        functionDescriptorImplMo124683L0.m125123X0(this.f161234r);
        functionDescriptorImplMo124683L0.m125129e1(this.f161235s);
        functionDescriptorImplMo124683L0.m125133i1(this.f161236t);
        functionDescriptorImplMo124683L0.m125132h1(this.f161241y);
        functionDescriptorImplMo124683L0.m125122W0(this.f161237u);
        functionDescriptorImplMo124683L0.m125121V0(this.f161238v);
        functionDescriptorImplMo124683L0.mo125124Y0(this.f161242z);
        functionDescriptorImplMo124683L0.m125127b1(copyConfiguration.f161259q);
        functionDescriptorImplMo124683L0.m125126a1(copyConfiguration.f161262t);
        functionDescriptorImplMo124683L0.mo125125Z0(copyConfiguration.f161264v != null ? copyConfiguration.f161264v.booleanValue() : this.f161217A);
        if (!copyConfiguration.f161263u.isEmpty() || this.f161223G != null) {
            Map<CallableDescriptor.UserDataKey<?>, Object> map = copyConfiguration.f161263u;
            Map<CallableDescriptor.UserDataKey<?>, Object> map2 = this.f161223G;
            if (map2 != null) {
                for (Map.Entry<CallableDescriptor.UserDataKey<?>, Object> entry : map2.entrySet()) {
                    if (!map.containsKey(entry.getKey())) {
                        map.put(entry.getKey(), entry.getValue());
                    }
                }
            }
            if (map.size() == 1) {
                functionDescriptorImplMo124683L0.f161223G = Collections.singletonMap(map.keySet().iterator().next(), map.values().iterator().next());
            } else {
                functionDescriptorImplMo124683L0.f161223G = map;
            }
        }
        if (copyConfiguration.f161256n || mo124881A0() != null) {
            functionDescriptorImplMo124683L0.m125113d1((mo124881A0() != null ? mo124881A0() : this).mo124820c(typeSubstitutorM129495c));
        }
        if (copyConfiguration.f161255m && !mo124810a().mo124812g().isEmpty()) {
            if (copyConfiguration.f161243a.mo126055f()) {
                Function0<Collection<FunctionDescriptor>> function0 = this.f161219C;
                if (function0 != null) {
                    functionDescriptorImplMo124683L0.f161219C = function0;
                    return functionDescriptorImplMo124683L0;
                }
                functionDescriptorImplMo124683L0.mo124816T(mo124812g());
                return functionDescriptorImplMo124683L0;
            }
            functionDescriptorImplMo124683L0.f161219C = new C41167a(typeSubstitutorM129495c);
        }
        return functionDescriptorImplMo124683L0;
    }

    @NotNull
    /* renamed from: N0 */
    public final SourceElement m125115N0(boolean z14, FunctionDescriptor functionDescriptor) {
        SourceElement sourceElementMo124660i;
        if (z14) {
            if (functionDescriptor == null) {
                functionDescriptor = mo124810a();
            }
            sourceElementMo124660i = functionDescriptor.mo124660i();
        } else {
            sourceElementMo124660i = SourceElement.f161032a;
        }
        if (sourceElementMo124660i == null) {
            m125114r0(27);
        }
        return sourceElementMo124660i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: P */
    public <V> V mo124809P(CallableDescriptor.UserDataKey<V> userDataKey) {
        Map<CallableDescriptor.UserDataKey<?>, Object> map = this.f161223G;
        if (map == null) {
            return null;
        }
        return (V) map.get(userDataKey);
    }

    /* renamed from: Q0 */
    public boolean mo125116Q0() {
        return this.f161242z;
    }

    @NotNull
    /* renamed from: R0 */
    public FunctionDescriptorImpl mo125117R0(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, @NotNull List<ReceiverParameterDescriptor> list, @NotNull List<? extends TypeParameterDescriptor> list2, @NotNull List<ValueParameterDescriptor> list3, KotlinType kotlinType, Modality modality, @NotNull DescriptorVisibility descriptorVisibility) {
        if (list == null) {
            m125114r0(5);
        }
        if (list2 == null) {
            m125114r0(6);
        }
        if (list3 == null) {
            m125114r0(7);
        }
        if (descriptorVisibility == null) {
            m125114r0(8);
        }
        this.f161224h = CollectionsKt.m123352q1(list2);
        this.f161225i = CollectionsKt.m123352q1(list3);
        this.f161226j = kotlinType;
        this.f161230n = modality;
        this.f161231o = descriptorVisibility;
        this.f161228l = receiverParameterDescriptor;
        this.f161229m = receiverParameterDescriptor2;
        this.f161227k = list;
        for (int i14 = 0; i14 < list2.size(); i14++) {
            TypeParameterDescriptor typeParameterDescriptor = list2.get(i14);
            if (typeParameterDescriptor.getIndex() != i14) {
                throw new IllegalStateException(typeParameterDescriptor + " index is " + typeParameterDescriptor.getIndex() + " but position is " + i14);
            }
        }
        for (int i15 = 0; i15 < list3.size(); i15++) {
            ValueParameterDescriptor valueParameterDescriptor = list3.get(i15);
            if (valueParameterDescriptor.getIndex() != i15) {
                throw new IllegalStateException(valueParameterDescriptor + "index is " + valueParameterDescriptor.getIndex() + " but position is " + i15);
            }
        }
        return this;
    }

    @NotNull
    /* renamed from: S0 */
    public CopyConfiguration m125118S0(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m125114r0(24);
        }
        return new CopyConfiguration(this, typeSubstitutor.m129686j(), mo124658b(), mo124663l(), getVisibility(), mo124818h(), mo124814j(), mo124808D0(), mo124813h0(), getReturnType(), null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: T */
    public void mo124816T(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            m125114r0(17);
        }
        this.f161218B = collection;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (((FunctionDescriptor) it.next()).mo124883U()) {
                this.f161240x = true;
                return;
            }
        }
    }

    /* renamed from: T0 */
    public final void m125119T0() {
        Function0<Collection<FunctionDescriptor>> function0 = this.f161219C;
        if (function0 != null) {
            this.f161218B = function0.invoke();
            this.f161219C = null;
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    /* renamed from: U */
    public boolean mo124883U() {
        return this.f161240x;
    }

    /* renamed from: U0 */
    public <V> void m125120U0(CallableDescriptor.UserDataKey<V> userDataKey, Object obj) {
        if (this.f161223G == null) {
            this.f161223G = new LinkedHashMap();
        }
        this.f161223G.put(userDataKey, obj);
    }

    /* renamed from: V0 */
    public void m125121V0(boolean z14) {
        this.f161238v = z14;
    }

    /* renamed from: W0 */
    public void m125122W0(boolean z14) {
        this.f161237u = z14;
    }

    /* renamed from: X0 */
    public void m125123X0(boolean z14) {
        this.f161234r = z14;
    }

    /* renamed from: Y */
    public <R, D> R mo124833Y(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14) {
        return declarationDescriptorVisitor.mo124052l(this, d14);
    }

    /* renamed from: Y0 */
    public void mo125124Y0(boolean z14) {
        this.f161242z = z14;
    }

    /* renamed from: Z0 */
    public void mo125125Z0(boolean z14) {
        this.f161217A = z14;
    }

    /* renamed from: a1 */
    public final void m125126a1(boolean z14) {
        this.f161240x = z14;
    }

    /* renamed from: b1 */
    public final void m125127b1(boolean z14) {
        this.f161239w = z14;
    }

    /* renamed from: c1 */
    public void m125128c1(boolean z14) {
        this.f161233q = z14;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: e0 */
    public ReceiverParameterDescriptor mo124811e0() {
        return this.f161229m;
    }

    /* renamed from: e1 */
    public void m125129e1(boolean z14) {
        this.f161235s = z14;
    }

    /* renamed from: f1 */
    public void m125130f1(boolean z14) {
        this.f161232p = z14;
    }

    @NotNull
    /* renamed from: g */
    public Collection<? extends FunctionDescriptor> mo124812g() {
        m125119T0();
        Collection<? extends FunctionDescriptor> collection = this.f161218B;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            m125114r0(14);
        }
        return collection;
    }

    /* renamed from: g1 */
    public void m125131g1(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m125114r0(11);
        }
        this.f161226j = kotlinType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    public KotlinType getReturnType() {
        return this.f161226j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> list = this.f161224h;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility descriptorVisibility = this.f161231o;
        if (descriptorVisibility == null) {
            m125114r0(16);
        }
        return descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: h */
    public CallableMemberDescriptor.Kind mo124818h() {
        CallableMemberDescriptor.Kind kind = this.f161221E;
        if (kind == null) {
            m125114r0(21);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: h0 */
    public ReceiverParameterDescriptor mo124813h0() {
        return this.f161228l;
    }

    /* renamed from: h1 */
    public void m125132h1(boolean z14) {
        this.f161241y = z14;
    }

    /* renamed from: i1 */
    public void m125133i1(boolean z14) {
        this.f161236t = z14;
    }

    public boolean isExternal() {
        return this.f161234r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isInfix() {
        if (this.f161233q) {
            return true;
        }
        Iterator<? extends FunctionDescriptor> it = mo124810a().mo124812g().iterator();
        while (it.hasNext()) {
            if (it.next().isInfix()) {
                return true;
            }
        }
        return false;
    }

    public boolean isInline() {
        return this.f161235s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isOperator() {
        if (this.f161232p) {
            return true;
        }
        Iterator<? extends FunctionDescriptor> it = mo124810a().mo124812g().iterator();
        while (it.hasNext()) {
            if (it.next().isOperator()) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    public boolean isSuspend() {
        return this.f161241y;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: j */
    public List<ValueParameterDescriptor> mo124814j() {
        List<ValueParameterDescriptor> list = this.f161225i;
        if (list == null) {
            m125114r0(19);
        }
        return list;
    }

    /* renamed from: j1 */
    public void m125134j1(@NotNull DescriptorVisibility descriptorVisibility) {
        if (descriptorVisibility == null) {
            m125114r0(10);
        }
        this.f161231o = descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: k0 */
    public boolean mo124662k0() {
        return this.f161238v;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    @NotNull
    /* renamed from: l */
    public Modality mo124663l() {
        Modality modality = this.f161230n;
        if (modality == null) {
            m125114r0(15);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor
    @NotNull
    /* renamed from: n */
    public FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> mo124884n() {
        CopyConfiguration copyConfigurationM125118S0 = m125118S0(TypeSubstitutor.f163843b);
        if (copyConfigurationM125118S0 == null) {
            m125114r0(23);
        }
        return copyConfigurationM125118S0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: q0 */
    public boolean mo124815q0() {
        return this.f161217A;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: t0 */
    public boolean mo124669t0() {
        return this.f161237u;
    }

    /* renamed from: z */
    public boolean mo124686z() {
        return this.f161236t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* renamed from: c */
    public FunctionDescriptor mo124820c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m125114r0(22);
        }
        return typeSubstitutor.m129687k() ? this : m125118S0(typeSubstitutor).mo124893i(mo124810a()).mo124891g().m125150J(true).build();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a */
    public FunctionDescriptor mo124810a() {
        FunctionDescriptor functionDescriptor = this.f161220D;
        ?? Mo124810a = this;
        if (functionDescriptor != this) {
            Mo124810a = functionDescriptor.mo124810a();
        }
        if (Mo124810a == 0) {
            m125114r0(20);
        }
        return Mo124810a;
    }
}
