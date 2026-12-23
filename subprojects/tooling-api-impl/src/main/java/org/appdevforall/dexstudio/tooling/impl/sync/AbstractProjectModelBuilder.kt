package org.appdevforall.dexstudio.tooling.impl.sync

import org.appdevforall.dexstudio.project.GradleModels

/**
 * Abstract implementation of [IProjectModelBuilder].
 *
 * @author Akash Yadav
 */
abstract class AbstractProjectModelBuilder<P> :
	AbstractModelBuilder<P, GradleModels.GradleProject>(),
	IProjectModelBuilder<P>
