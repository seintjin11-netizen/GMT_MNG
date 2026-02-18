<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script src="<c:url value="/static/js/cytoscape/cytoscape.min.js"/>"></script>
<script src="<c:url value="/static/js/cytoscape/layout-base.js"/>"></script>
<script src="<c:url value="/static/js/cytoscape/cose-base.js"/>"></script>
<script src="<c:url value="/static/js/cytoscape/cytoscape-fcose.js"/>"></script>
<script src="<c:url value="/static/js/cytoscape/cytoscape-cxtmenu.js"/>"></script>
<script src="<c:url value="/static/js/cytoscape/cytoscape-automove.js"/>"></script>
<style type="text/css">
#cy {
  width: 100%;
  height: 600px;
  display: block;
}
</style>
<script type="text/javascript">
	var cy;
	var layout;
	var elementType = {
		"1": "ACP",
	    "2": "AE",
	    "3": "CNT",
	    "4": "CIN",
	    "5": "CB",
	    "9": "GRP",
	    "10": "LCP",
	    "13": "MGO",
	    "14": "NOD",
	    "16": "CSR",
	    "17": "REQ",
	    "18": "SGN",
	    "23": "SUB",
	    "24": "SMD",
	    "27": "MMS",
	    "28": "FCNT",
	    "29": "TS",
	    "30": "TSI",
	    "38": "TM",
	    "39": "TR",
	    "99": "RSP"
	};
	var layoutOptions = {
			name: 'fcose',
	  // 'draft', 'default' or 'proof' 
	  // - "draft" only applies spectral layout 
	  // - "default" improves the quality with incremental layout (fast cooling rate)
	  // - "proof" improves the quality with incremental layout (slow cooling rate) 
	  quality: "default",
	  // Use random node positions at beginning of layout
	  // if this is set to false, then quality option must be "proof"
	  randomize: true, 
	  // Whether or not to animate the layout
	  animate: true, 
	  // Duration of animation in ms, if enabled
	  animationDuration: 1000, 
	  // Easing of animation, if enabled
	  animationEasing: undefined, 
	  // Fit the viewport to the repositioned nodes
	  fit: true, 
	  // Padding around layout
	  padding: 30,
	  // Whether to include labels in node dimensions. Valid in "proof" quality
	  nodeDimensionsIncludeLabels: false,
	  // Whether or not simple nodes (non-compound nodes) are of uniform dimensions
	  uniformNodeDimensions: false,
	  // Whether to pack disconnected components - cytoscape-layout-utilities extension should be registered and initialized
	  packComponents: true,
	  // Layout step - all, transformed, enforced, cose - for debug purpose only
	  step: "all",
	  
	  /* spectral layout options */
	  
	  // False for random, true for greedy sampling
	  samplingType: true,
	  // Sample size to construct distance matrix
	  sampleSize: 25,
	  // Separation amount between nodes
	  nodeSeparation: 75,
	  // Power iteration tolerance
	  piTol: 0.0000001,
	  
	  /* incremental layout options */
	  
	  // Node repulsion (non overlapping) multiplier
	  nodeRepulsion: node => 4500,
	  // Ideal edge (non nested) length
	  idealEdgeLength: edge => 50,
	  // Divisor to compute edge forces
	  edgeElasticity: edge => 0.45,
	  // Nesting factor (multiplier) to compute ideal edge length for nested edges
	  nestingFactor: 0.1,
	  // Maximum number of iterations to perform - this is a suggested value and might be adjusted by the algorithm as required
	  numIter: 2500,
	  // For enabling tiling
	  tile: true,
	  // The comparison function to be used while sorting nodes during tiling operation.
	  // Takes the ids of 2 nodes that will be compared as a parameter and the default tiling operation is performed when this option is not set.
	  // It works similar to ``compareFunction`` parameter of ``Array.prototype.sort()``
	  // If node1 is less then node2 by some ordering criterion ``tilingCompareBy(nodeId1, nodeId2)`` must return a negative value
	  // If node1 is greater then node2 by some ordering criterion ``tilingCompareBy(nodeId1, nodeId2)`` must return a positive value
	  // If node1 is equal to node2 by some ordering criterion ``tilingCompareBy(nodeId1, nodeId2)`` must return 0
	  tilingCompareBy: undefined, 
	  // Represents the amount of the vertical space to put between the zero degree members during the tiling operation(can also be a function)
	  tilingPaddingVertical: 10,
	  // Represents the amount of the horizontal space to put between the zero degree members during the tiling operation(can also be a function)
	  tilingPaddingHorizontal: 10,
	  // Gravity force (constant)
	  gravity: 0.25,
	  // Gravity range (constant) for compounds
	  gravityRangeCompound: 1.5,
	  // Gravity force (constant) for compounds
	  gravityCompound: 1.0,
	  // Gravity range (constant)
	  gravityRange: 3.8, 
	  // Initial cooling factor for incremental layout  
	  initialEnergyOnIncremental: 0.3,

	  /* constraint options */

	  // Fix desired nodes to predefined positions
	  // [{nodeId: 'n1', position: {x: 100, y: 200}}, {...}]
	  fixedNodeConstraint: undefined,
	  // Align desired nodes in vertical/horizontal direction
	  // {vertical: [['n1', 'n2'], [...]], horizontal: [['n2', 'n4'], [...]]}
	  alignmentConstraint: undefined,
	  // Place two nodes relatively in vertical/horizontal direction
	  // [{top: 'n1', bottom: 'n2', gap: 100}, {left: 'n3', right: 'n4', gap: 75}, {...}]
	  relativePlacementConstraint: undefined,

	  /* layout event callbacks */
	  ready: () => {}, // on layoutready
	  stop: () => {} // on layoutstop
	};
	var cxtDefault = {
	  menuRadius: function(ele){ return 100; }, // the outer radius (node center to the end of the menu) in pixels. It is added to the rendered size of the node. Can either be a number or function as in the example.
	  selector: 'node', // elements matching this Cytoscape.js selector will trigger cxtmenus
	  commands: [ // an array of commands to list in the menu or a function that returns the array
	    
	    { 
	      fillColor: 'rgba(205, 178, 205, 0.75)', // optional: custom background color for item
	      content: 'command1', // html/text content to be displayed in the menu
	      contentStyle: {}, // css key:value pairs to set the command's css in js if you want
	      select: function(ele){ // a function to execute when the command is selected
	        console.log( ele.id() ) // `ele` holds the reference to the active element
	      },
	      hover: function(ele){ // a function to execute when the command is hovered
	        console.log( ele.id() ) // `ele` holds the reference to the active element
	      },
	      enabled: true // whether the command is selectable
	    },
	    { 
	      fillColor: 'rgba(178, 205, 205, 0.75)', // optional: custom background color for item
	      content: 'command2', // html/text content to be displayed in the menu
	      contentStyle: {}, // css key:value pairs to set the command's css in js if you want
	      select: function(ele){ // a function to execute when the command is selected
	        console.log( ele.id() ) // `ele` holds the reference to the active element
	      },
	      hover: function(ele){ // a function to execute when the command is hovered
	        console.log( ele.id() ) // `ele` holds the reference to the active element
	      },
	      enabled: true // whether the command is selectable
	    },
	    { 
	      fillColor: 'rgba(205, 205, 178, 0.75)', // optional: custom background color for item
	      content: 'command3', // html/text content to be displayed in the menu
	      contentStyle: {}, // css key:value pairs to set the command's css in js if you want
	      select: function(ele){ // a function to execute when the command is selected
	        console.log( ele.id() ) // `ele` holds the reference to the active element
	      },
	      hover: function(ele){ // a function to execute when the command is hovered
	        console.log( ele.id() ) // `ele` holds the reference to the active element
	      },
	      enabled: true // whether the command is selectable
	    }
	    
	  ], // function( ele ){ return [ /*...*/ ] }, // a function that returns commands or a promise of commands
	  fillColor: 'rgba(0, 0, 0, 0.75)', // the background colour of the menu
	  activeFillColor: 'rgba(1, 105, 217, 0.75)', // the colour used to indicate the selected command
	  activePadding: 20, // additional size in pixels for the active command
	  indicatorSize: 24, // the size in pixels of the pointer to the active command, will default to the node size if the node size is smaller than the indicator size, 
	  separatorWidth: 3, // the empty spacing in pixels between successive commands
	  spotlightPadding: 4, // extra spacing in pixels between the element and the spotlight
	  adaptativeNodeSpotlightRadius: false, // specify whether the spotlight radius should adapt to the node size
	  minSpotlightRadius: 24, // the minimum radius in pixels of the spotlight (ignored for the node if adaptativeNodeSpotlightRadius is enabled but still used for the edge & background)
	  maxSpotlightRadius: 38, // the maximum radius in pixels of the spotlight (ignored for the node if adaptativeNodeSpotlightRadius is enabled but still used for the edge & background)
	  openMenuEvents: 'cxttapstart taphold', // space-separated cytoscape events that will open the menu; only `cxttapstart` and/or `taphold` work here
	  itemColor: 'white', // the colour of text in the command's content
	  itemTextShadowColor: 'transparent', // the text shadow colour of the command's content
	  zIndex: 9999, // the z-index of the ui div
	  atMouse: false, // draw menu at mouse position
	  outsideMenuCancel: false // if set to a number, this will cancel the command if the pointer is released outside of the spotlight, padded by the number given 
	};
	var automoveDefaults = {
	  // specify nodes that should be automoved with one of
	  // - a function that returns true for matching nodes
	  // - a selector that matches the nodes
	  // - a collection of nodes (very good for performance)
	  nodesMatching: function( node ){ return false; },

	  // specify how a node's position should be updated with one of
	  // - function( node ){ return { x: 1, y: 2 }; } => put the node where the function returns
	  // - { x1, y1, x2, y2 } => constrain the node position within the bounding box (in model co-ordinates)
	  // - { x1, y1, x2, y2, type: 'inside' } => constrain the node position within the bounding box (in model co-ordinates)
	  // - { x1, y1, x2, y2, type: 'outside' } => constrain the node position outside the bounding box (in model co-ordinates)
	  // - 'mean' => put the node in the average position of its neighbourhood
	  // - 'viewport' => keeps the node body within the viewport
	  // - 'drag' => matching nodes are effectively dragged along
	  reposition: 'mean',

	  // specify when the repositioning should occur by specifying a function that
	  // calls update() when reposition updates should occur
	  // - function( update ){ /* ... */ update(); } => a manual function for updating
	  // - 'matching' => automatically update on position events for nodesMatching
	  // - set efficiently and automatically for
	  //   - reposition: 'mean'
	  //   - reposition: { x1, y1, x2, y2 }
	  //   - reposition: 'viewport'
	  //   - reposition: 'drag'
	  // - default/undefined => on a position event for any node (not as efficient...)
	  when: undefined,



	  //
	  // customisation options for non-function `reposition` values
	  //

	  // `reposition: 'mean'`

	    // specify nodes that should be ignored in the mean calculation
	    // - a function that returns true for nodes to be ignored
	    // - a selector that matches the nodes to be ignored
	    // - a collection of nodes to be ignored (very good for performance)
	    meanIgnores: function( node ){ return false; },

	    // specify whether moving a particular `nodesMatching` node causes repositioning
	    // - true : the mid node can't be independently moved/dragged
	    // - false : the mid node can be independently moved/dragged (useful if you want the mid node to use `reposition: 'drag' in another rule with its neighbourhood`)
	    meanOnSelfPosition: function( node ){ return true; },

	  // `reposition: 'drag'`

	    // specify nodes that when dragged cause the matched nodes to move along (i.e. the master nodes)
	    // - a function that returns true for nodes to be listened to for drag events
	    // - a selector that matches the nodes to be listened to for drag events
	    // - a collection of nodes to be listened to for drag events (very good for performance)
	    dragWith: function( node ){ return false; }
	};
	$(document).ready(function(){
		cy = cytoscape({
			container : $('#cy'),
			style: [ // the stylesheet for the graph
			  {
			    selector: 'node',
			    style: {
			      'background-color': '#666',
			      'label': 'data(label)',
			      'font-size':5,
			      'width':10,
			      'height':10
			    }
			  },
			  {
			    selector: 'edge',
			    style: {
			      'width': 2,
			      'line-color': '#ccc',
			      'target-arrow-color': '#ccc',
			      'target-arrow-shape': 'triangle',
			      'curve-style': 'bezier'
			    }
			  }
			]
		});
		
		cy.cxtmenu( cxtDefault );
		cy.automove( automoveDefaults );
		
		cy.on('tap', 'node', function(event){
			var node = event.target;
			console.log(node.data('ri'));
			var expanded = node.data('expanded');
			if( expanded == false){
				selectNodeGroup(node.data('ri'));
			}else{
				cy.remove('[pi^="'+node.data('ri')+'"]');
				node.data('expanded', false);
				layout = cy.layout(layoutOptions);
				layout.run();
			}
		});
		
		selectNodeGroup('');
	});
	
	function selectNodeGroup(ri){
		$.ajax({
			url:'/selectNodeGroup',
			method:'post',
			data:{'ri':ri},
			dataType:'json',
			success: function(data, status, xhr){
				console.log(data);
				if(ri=='' || data.length > 1){
					var rootNode;
					$.each(data, function(index, item){
						var id = item.ri.replaceAll('/','_');
						item.id = id;
						item.label = '['+elementType[item.ty]+']'+item.rn;
						if(cy.$('#'+id).length == 0){
							if(ri!='' && item.ri != ri){
								item.expanded = false;
								var node = cy.add({
									group:'nodes',
									data: item
								});
								setNodeColor(node, elementType[item.ty]);
								cy.add({
									group:'edges',
									data: {
										id:ri.replaceAll('/','_')+'-'+id,
										source:ri.replaceAll('/','_'),
										target:id
									}
								});
							}else{
								if(data.length>1){
									item.expanded = true;
								}else{
									item.expanded = false;
								}
								var node = cy.add({
									group:'nodes',
									data: item
								});
								setNodeColor(node, elementType[item.ty]);
								rootNode = id;
							}
						}else{
							cy.$('#'+id).data('expanded', true);
						}
					});
					layout = cy.layout(layoutOptions);
					layout.run();
					
					var pi = cy.$('[ri="'+ri+'"]').data('pi');
					cy.automove({
						nodesMatching: cy.$('[pi^="'+ri+'"]').nodes(),
						reposition: 'drag',
						dragWith: cy.$('[ri="'+ri+'"]')
					});
				}
			},
			error: function(data, status, err){
				console.log(data);
			},
			complete: function(){
				
			}
		});
	}
	
	function setNodeColor(node, ty){
		var color = '#000000';
		switch(ty){
			case 'ACP':
				color = '#0040FF';
				break;
			case 'AE':
				color = '#FFFF00';
				break;
			case 'CNT':
				color = '#40FF00';
				break;
			case 'CIN':
				color = '#00FFFF';
				break;
			case 'CB':
				color = '#FF0000';
				break;
			case 'GRP':
				color = '#FFAA28';
				break;
			case 'LCP':
				color = '#A4A4A4';
				break;
			case 'MGO':
				color = '#FAB7B7';
				break;
			case 'NOD':
				color = '#FF9DFF';
				break;
			case 'CSR':
				color = '#FF8000';
				break;
			case 'REQ':
				color = '#A4A4A4';
				break;
			case 'SGN':
				color = '#A4A4A4';
				break;
			case 'SUB':
				color = '#A4A4A4';
				break;
			case 'SMD':
				color = '#0078FF';
				break;
			case 'MMS':
				color = '#A4A4A4';
				break;
			case 'TS':
				color = '#13C7A3';
				break;
			case 'TSI':
				color = '#13C7A3';
				break;
			case 'TM':
				color = '#A4A4A4';
				break;
			case 'TR':
				color = '#A4A4A4';
				break;
			case 'RSP':
				color = '#A4A4A4';
				break;
		}
		node.style('background-color', color);
	}
</script>
</head>
<body>
	<div id="cy"></div>
</body>
</html>